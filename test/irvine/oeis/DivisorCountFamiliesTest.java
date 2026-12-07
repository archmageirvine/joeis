package irvine.oeis;

import java.util.Arrays;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.a005.A005179;
import irvine.oeis.a038.A038547;
import irvine.oeis.a122.A122375;
import irvine.oeis.a122.A122376;
import irvine.oeis.a122.A122810;
import irvine.oeis.a122.A122811;
import junit.framework.TestCase;

/**
 * Test exact divisor-count minimization and the derived direct accessors.
 * @author Gregory Morse
 */
public class DivisorCountFamiliesTest extends TestCase {

  public void testMinima() {
    final int[] counts = new int[20001];
    for (int d = 1; d < counts.length; ++d) {
      for (int n = d; n < counts.length; n += d) {
        ++counts[n];
      }
    }
    final DirectSequence all = new A005179();
    final DirectSequence odd = new A038547();
    final boolean[] seenAll = new boolean[counts.length];
    final boolean[] seenOdd = new boolean[counts.length];
    for (int n = 1; n < counts.length; ++n) {
      final int d = counts[n];
      if (!seenAll[d]) {
        seenAll[d] = true;
        assertEquals(Z.valueOf(n), all.a(d));
      }
      if ((n & 1) != 0 && !seenOdd[d]) {
        seenOdd[d] = true;
        assertEquals(Z.valueOf(n), odd.a(d));
      }
    }
  }

  public void testAccessors() {
    for (final DirectSequence seq : new DirectSequence[] {new A122375(), new A122376(), new A122810(), new A122811()}) {
      for (int n = 1; n <= 256; ++n) {
        final Z expected = seq.next();
        assertEquals(expected, seq.a(n));
        assertEquals(expected, seq.a(Z.valueOf(n)));
      }
    }
  }

  public void testOmittedSignature() {
    final DivisorCountMinimum.Result all = DivisorCountMinimum.compute(Z.valueOf(3888), 2);
    final DivisorCountMinimum.Result odd = DivisorCountMinimum.compute(Z.valueOf(3888), 3);
    assertEquals(Z.valueOf(130363833600L), all.value());
    assertEquals(Z.valueOf(45221482481175L), odd.value());
    assertEquals(all.exponents().length, odd.exponents().length);
    assertFalse(Arrays.equals(all.exponents(), odd.exponents()));
  }
}
