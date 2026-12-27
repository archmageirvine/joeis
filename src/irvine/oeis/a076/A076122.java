package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A076122 a(1)=1, a(2)=2 and then n^2 times a(n) is the product of its neighbors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A076122 extends FiniteSequence {

  /** Construct the sequence. */
  public A076122() {
    super(1, FINITE, Z.ONE, Z.TWO);
    Z a = Z.ONE;
    Z b = Z.TWO;
    for (long n = 2; ; ++n) {
      final Z[] qr = b.multiply(n * n).divideAndRemainder(a);
      if (!qr[1].isZero()) {
        return;
      }
      add(qr[0]);
      a = b;
      b = qr[0];
    }
  }
}
