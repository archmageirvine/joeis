package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a091.A091732;
import irvine.oeis.a362.A362484;
import irvine.oeis.a362.A362485;
import junit.framework.TestCase;

/**
 * Independent exhaustive bounded tests for the infinitary totient inverse.
 * @author Gregory Morse
 */
public class InfinitaryInverseTest extends TestCase {

  public void testAllSmallPreimages() {
    final int max = 28;
    final List<List<Z>> rows = new ArrayList<>();
    for (int n = 0; n <= max; ++n) {
      rows.add(new ArrayList<>());
    }
    final Sequence phi = new A091732();
    // For q >= 3, (q-1)^2 >= q; the exceptional Fermi-Dirac prime
    // 2 contributes this single factor of 2 to the upper bound.
    for (int m = 1; m <= 2 * max * max; ++m) {
      final Z value = phi.next();
      if (value.compareTo(Z.valueOf(max)) <= 0) {
        rows.get(value.intValueExact()).add(Z.valueOf(m));
      }
    }
    final Sequence inverse = new A362484();
    final Sequence counts = new A362485();
    for (int n = 1; n <= max; ++n) {
      assertEquals(Z.valueOf(rows.get(n).size()), counts.next());
      for (final Z value : rows.get(n)) {
        assertEquals(value, inverse.next());
      }
    }
  }
}
