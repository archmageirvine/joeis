package irvine.oeis;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000040;
import junit.framework.TestCase;

/**
 * Independent bounded generation for the increasing prime-power merge.
 * @author Gregory Morse
 */
public class PrimePowerMergeSequenceTest extends TestCase {

  public void testCubesAndHigher() {
    final int limit = 100000;
    final TreeSet<Integer> expected = new TreeSet<>();
    for (int p = 2; p * p * p <= limit; ++p) {
      boolean prime = true;
      for (int k = 2; k * k <= p; ++k) {
        prime &= p % k != 0;
      }
      if (prime) {
        for (int power = p * p * p; power <= limit; power *= p) {
          expected.add(power);
        }
      }
    }
    final Sequence actual = new PrimePowerMergeSequence(new A000040(), new A000027().skip(2));
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), actual.next());
    }
    assertTrue(actual.next().compareTo(Z.valueOf(limit)) > 0);
  }
}
