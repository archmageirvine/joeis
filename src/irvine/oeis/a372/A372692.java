package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A372692 The sum of infinitary divisors of the smallest number k such that k*n is a number whose number of divisors is a power of 2 (A036537).
 * @author Gregory Morse
 */
public class A372692 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A372692() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= 2 * Integer.highestOneBit(e) - 1 - e; ++k) {
        if ((k & e) == 0) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
