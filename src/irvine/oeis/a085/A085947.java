package irvine.oeis.a085;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A085947 a(1) = 1, a(2) = 2 and a(n) = smallest number not included earlier that divides the sum of the two previous terms.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085947 extends FiniteSequence {

  /** Construct the sequence. */
  public A085947() {
    super(1, FINITE, Z.ONE, Z.TWO);
    int a = 1;
    int b = 2;
    final BitSet seen = new BitSet();
    seen.set(a);
    seen.set(b);
    while (true) {
      final int sum = a + b;
      int d = 1;
      while (d <= sum && (seen.get(d) || sum % d != 0)) {
        ++d;
      }
      if (d > sum) {
        return;
      }
      add(Z.valueOf(d));
      seen.set(d);
      a = b;
      b = d;
    }
  }
}
