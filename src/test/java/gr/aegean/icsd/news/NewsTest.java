package gr.aegean.icsd.news;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class NewsTest {
    private List<Category> categories;
    private News draft;

    @BeforeEach
    void setUp() {
        categories = List.of(Category.TECHNOLOGY, Category.SCIENCE);
        draft = News.createDraft("Αρχικός τίτλος", "Κείμενο είδησης", categories);
    }

    @Test
    @DisplayName("Η νέα είδηση είναι πρόχειρη")
    void shouldCreateNewsAsDraft() {
        assertEquals(NewsStatus.DRAFT, draft.getStatus());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    @DisplayName("Η δημιουργία απαιτεί τίτλο με κείμενο")
    void shouldRejectMissingOrBlankTitle(String title) {
        assertThrows(IllegalArgumentException.class,
                () -> News.createDraft(title, "Κείμενο", categories));
    }

    @Disabled("TODO 1")
    @Test
    @DisplayName("Αφαιρούνται τα κενά στα άκρα και διατηρείται η σειρά των κατηγοριών")
    void shouldTrimTextAndKeepCategories() {
        // Δημιουργήστε την είδηση και ελέγξτε τίτλο, περιεχόμενο και σειρά κατηγοριών.
        fail("Συμπληρώστε τη δοκιμή 1");
    }

    @Disabled("TODO 2α")
    @ParameterizedTest(name = "Αποδεκτό μήκος τίτλου {0}")
    @ValueSource(ints = {1, 199, 200})
    void shouldAcceptValidTitleLengths(int length) {
        // Με "α".repeat(length) δημιουργήστε τίτλο και ελέγξτε ότι αποθηκεύεται ολόκληρος στο αντικείμενο.
        fail("Συμπληρώστε τη δοκιμή 2α");
    }

    @Disabled("TODO 2β")
    @Test
    @DisplayName("Απορρίπτεται τίτλος μήκους 201")
    void shouldRejectTooLongTitle() {
        // Ελέγξτε την εξαίρεση για τίτλο 201 χαρακτήρων κατά τη δημιουργία.
        fail("Συμπληρώστε τη δοκιμή 2β");
    }

    @Disabled("TODO 3")
    @Test
    @DisplayName("Η δημιουργία απαιτεί τουλάχιστον μία κατηγορία")
    void shouldRejectEmptyCategories() {
        // Δώστε έγκυρο τίτλο και περιεχόμενο, αλλά κενή λίστα κατηγοριών. Ελέγξτε την εξαίρεση.
        fail("Συμπληρώστε τη δοκιμή 3");
    }

    @Disabled("TODO 4")
    @ParameterizedTest(name = "Αλλαγή τίτλου σε {1}")
    @CsvSource({
        "Νέα της ημέρας, Νέα της ημέρας",
        "'  Εκδηλώσεις στη Σάμο  ', Εκδηλώσεις στη Σάμο"
    })
    void shouldChangeOnlyDraftTitle(String input, String expected) {
        // Αλλάξτε τον τίτλο του αντικειμένου draft. Ελέγξτε τον νέο τίτλο και τα στοιχεία που πρέπει να παραμείνουν ίδια.
        fail("Συμπληρώστε τη δοκιμή 4");
    }

    @Disabled("TODO 5")
    @ParameterizedTest(name = "Δεν αλλάζει ο τίτλος σε κατάσταση {0}")
    @EnumSource(value = NewsStatus.class, names = {"UNDER_REVIEW", "REJECTED", "PUBLISHED"})
    void shouldPreventRenamingNonDraftNews(NewsStatus status) {
        News news = new News("Αρχικός τίτλος", "Κείμενο", categories, status);
        // Για κάθε κατάσταση ελέγξτε την εξαίρεση και μετά ότι ο αρχικός τίτλος διατηρήθηκε.
        fail("Συμπληρώστε τη δοκιμή 5");
    }
}
