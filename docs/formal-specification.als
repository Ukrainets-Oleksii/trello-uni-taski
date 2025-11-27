/*
 * Формальна специфікація системи управління задачами Trello-My
 * Верифікація обмежень системи в Alloy
 */

// Сигнатури для основних сутностей

sig Board {
    id: one ID,
    name: one String,
    lists: set TaskList
}

sig TaskList {
    id: one ID,
    name: one String,
    board: one Board,
    tasks: set Task
}

sig Task {
    id: one ID,
    title: one String,
    description: lone String,
    list: one TaskList,
    position: one Int
}

sig ID {}

sig String {}

// Факти (обмеження)

// 1. Кожна дошка має унікальний ID
fact uniqueBoardIds {
    all b1, b2: Board | b1.id = b2.id implies b1 = b2
}

// 2. Кожен список задач має унікальний ID
fact uniqueTaskListIds {
    all l1, l2: TaskList | l1.id = l2.id implies l1 = l2
}

// 3. Кожна задача має унікальний ID
fact uniqueTaskIds {
    all t1, t2: Task | t1.id = t2.id implies t1 = t2
}

// 4. Кожен список задач належить рівно одній дошці
fact taskListBelongsToOneBoard {
    all l: TaskList | one b: Board | l in b.lists
}

// 5. Кожна задача належить рівно одному списку
fact taskBelongsToOneList {
    all t: Task | one l: TaskList | t in l.tasks
}

// 6. Зв'язок між списками та дошками є двостороннім
fact bidirectionalBoardTaskList {
    all b: Board, l: TaskList | l in b.lists iff l.board = b
}

// 7. Зв'язок між задачами та списками є двостороннім
fact bidirectionalTaskListTask {
    all l: TaskList, t: Task | t in l.tasks iff t.list = l
}

// 8. Позиції задач у списку повинні бути унікальними
fact uniquePositionsInList {
    all l: TaskList | all t1, t2: l.tasks | 
        t1.position = t2.position implies t1 = t2
}

// 9. Позиції задач повинні бути невід'ємними
fact nonNegativePositions {
    all t: Task | t.position >= 0
}

// 10. Кожна дошка має хоча б один список задач (опціонально)
// Це можна змінити, якщо дозволяється створювати порожні дошки
fact boardHasAtLeastOneList {
    all b: Board | some b.lists
}

// 11. Кожен список задач має хоча б одну задачу (опціонально)
// Це можна змінити, якщо дозволяється створювати порожні списки
fact taskListHasAtLeastOneTask {
    all l: TaskList | some l.tasks
}

// Предикати для перевірки властивостей

// Перевірка, що задача не може належати двом спискам одночасно
pred taskInOneListOnly {
    all t: Task | one t.list
}

// Перевірка, що список не може належати двом дошкам одночасно
pred listInOneBoardOnly {
    all l: TaskList | one l.board
}

// Перевірка унікальності позицій у списку
pred uniquePositions {
    all l: TaskList | all disj t1, t2: l.tasks | 
        t1.position != t2.position
}

// Перевірка, що всі позиції послідовні (0, 1, 2, ...)
pred consecutivePositions {
    all l: TaskList | 
        let positions = l.tasks.position |
            (some positions implies 
                (positions = {i: Int | i >= 0 and i < #l.tasks}))
}

// Команди для перевірки

// Перевірка базової структури
run basicStructure {
    some Board
    some TaskList
    some Task
} for exactly 3 Board, exactly 5 TaskList, exactly 10 Task

// Перевірка обмеження "кожна задача в одному списку"
run taskInOneList {
    taskInOneListOnly
} for exactly 2 Board, exactly 4 TaskList, exactly 8 Task

// Перевірка обмеження "кожен список в одній дошці"
run listInOneBoard {
    listInOneBoardOnly
} for exactly 3 Board, exactly 6 TaskList, exactly 12 Task

// Перевірка унікальності позицій
run checkUniquePositions {
    uniquePositions
} for exactly 2 Board, exactly 3 TaskList, exactly 6 Task

// Перевірка послідовності позицій
run checkConsecutivePositions {
    consecutivePositions
} for exactly 2 Board, exactly 3 TaskList, exactly 6 Task

// Теореми для формальної верифікації

// Теорема 1: Кожна задача належить рівно одному списку
assert taskBelongsToExactlyOneList {
    all t: Task | one t.list
}
check taskBelongsToExactlyOneList for 5

// Теорема 2: Кожен список належить рівно одній дошці
assert listBelongsToExactlyOneBoard {
    all l: TaskList | one l.board
}
check listBelongsToExactlyOneBoard for 5

// Теорема 3: Позиції задач у списку унікальні
assert positionsAreUnique {
    all l: TaskList | all disj t1, t2: l.tasks | 
        t1.position != t2.position
}
check positionsAreUnique for 5

// Теорема 4: Немає циклічних залежностей
assert noCycles {
    no b: Board | b in b.^(lists.board)
}
check noCycles for 5

