package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a252.A252463;
import irvine.oeis.a253.A253563;
import irvine.oeis.a292.A292380;
import irvine.oeis.a292.A292381;
import irvine.oeis.a292.A292382;
import irvine.oeis.a292.A292383;
import irvine.oeis.a292.A292384;
import irvine.oeis.a356.A356300;
import junit.framework.TestCase;

/**
 * Tests for the hybrid-shift orbit and its conjugate tree.
 * @author Gregory Morse
 */
public class HybridOrbitTest extends TestCase {

  public void testOrbitDigits() {
    final A252463 parent = new A252463();
    final A292384 radixFour = new A292384();
    final DirectSequence[] masks = {new A292380(), new A292381(), new A292382(), new A292383()};
    for (int n = 1; n <= 256; ++n) {
      final Z[] expected = {Z.ZERO, Z.ZERO, Z.ZERO, Z.ZERO};
      Z power = Z.ONE;
      Z radix = Z.ZERO;
      int depth = 0;
      for (Z label = Z.valueOf(n); ; label = parent.a(label)) {
        final int digit = (int) label.mod(4);
        expected[digit] = expected[digit].setBit(depth++);
        radix = radix.add(power.multiply(digit));
        if (label.isOne()) {
          break;
        }
        power = power.shiftLeft(2);
      }
      assertEquals(radix, radixFour.a(n));
      for (int r = 0; r < masks.length; ++r) {
        assertEquals(expected[r], masks[r].a(n));
      }
    }
  }

  public void testAncestorInHeapOrder() {
    final Z[] labels = new Z[64];
    final A253563 order = new A253563();
    final A356300 tree = new A356300();
    for (int k = 0; k < labels.length; ++k) {
      labels[k] = order.next();
    }
    // A253563 uses its own zero-based labels, with parent index floor(k/2).
    for (int n = 0; n < labels.length; ++n) {
      for (int k = 0; k <= n; ++k) {
        int i = n;
        int j = k;
        while (i != j) {
          if (i > j) {
            i >>>= 1;
          } else {
            j >>>= 1;
          }
        }
        assertEquals(labels[i], tree.ancestor(labels[n], labels[k]));
      }
    }
  }
}
