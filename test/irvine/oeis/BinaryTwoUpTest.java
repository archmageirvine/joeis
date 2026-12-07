package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a354.A354169;
import junit.framework.TestCase;

/**
 * Check the sparse binary recurrence against unrestricted bit sets.
 * @author Gregory Morse
 */
public class BinaryTwoUpTest extends TestCase {

  public void testBinaryTwoUp() {
    final Sequence actual = new A354169();
    final List<Z> terms = new ArrayList<>();
    final Set<Z> used = new HashSet<>();
    for (int n = 0; n < 800; ++n) {
      Z forbidden = Z.ZERO;
      for (int k = (n + 1) / 2; k < n; ++k) {
        forbidden = forbidden.or(terms.get(k));
      }
      Z value = Z.ZERO;
      while (used.contains(value)) {
        // Enumerate all permitted masks, not just masks of weight at most two.
        value = value.or(forbidden).add(1).andNot(forbidden);
      }
      assertEquals(value, actual.next());
      terms.add(value);
      used.add(value);
    }
  }
}
