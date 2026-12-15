package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BinaryIndexSubsets.Condition;
import junit.framework.TestCase;

/**
 * Compare representative-set counts with independent assignment searches.
 * @author Gregory Morse
 */
public class BinaryIndexSubsetsTest extends TestCase {

  public void testImages() {
    final Sequence possible = new BinaryIndexSubsets(Condition.POSSIBLE, 1, false);
    final Sequence unique = new BinaryIndexSubsets(Condition.UNIQUE, 1, false);
    final Sequence maximal = new BinaryIndexSubsets(Condition.MAXIMAL, 1, false);
    for (int n = 0; n <= 9; ++n) {
      long all = 0;
      long one = 0;
      long bases = 0;
      for (int k = 0; k < (1 << n); ++k) {
        final BinarySetSystemSequence.Family f = new BinarySetSystemSequence.Family(Z.valueOf(k));
        if (!f.representatives().isZero()) {
          ++all;
          if (Z.ONE.equals(f.representativeSets())) {
            ++one;
          }
          if (Integer.bitCount(k) == Integer.SIZE - Integer.numberOfLeadingZeros(n)) {
            ++bases;
          }
        }
      }
      assertEquals(Z.valueOf(all), possible.next());
      assertEquals(Z.valueOf(one), unique.next());
      assertEquals(Z.valueOf(bases), maximal.next());
    }
  }

  public void testMinimal() {
    assertTrue(BinaryIndexSubsets.minimal(Z.valueOf(7)));
    assertFalse(BinaryIndexSubsets.minimal(Z.valueOf(15)));
  }
}
