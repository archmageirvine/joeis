package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the compact implementation with explicit word concatenation.
 * @author Gregory Morse
 */
public class LookToTheLeftSequenceTest extends TestCase {

  public void testWordAndStages() {
    for (int seed = 2; seed <= 5; ++seed) {
      final List<Integer> word = new ArrayList<>();
      for (int k = 1; k <= seed; ++k) {
        word.add(k);
      }
      final LookToTheLeftSequence seq = new LookToTheLeftSequence(seed);
      final Sequence length = new LookToTheLeftSequence.Stages(false);
      final Sequence sum = new LookToTheLeftSequence.Stages(true);
      for (int stage = 0; stage <= 7; ++stage) {
        if (seed == 2) {
          assertEquals(Z.valueOf(word.size()), length.next());
          assertEquals(Z.valueOf(word.stream().mapToInt(Integer::intValue).sum()), sum.next());
        }
        final int size = word.size();
        final int copies = word.get(size - 1);
        for (int copy = 0; copy < copies; ++copy) {
          for (int index = 0; index + 1 < size; ++index) {
            word.add(word.get(index));
          }
        }
      }
      for (int k = 1; k <= word.size(); ++k) {
        final Z expected = Z.valueOf(word.get(k - 1));
        assertEquals(expected, seq.a(k));
        assertEquals(expected, seq.next());
      }
    }
  }
}
