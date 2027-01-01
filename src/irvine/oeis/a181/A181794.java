package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A181794 Numbers n such that the number of even divisors of n is an even divisor of n.
 * @author Gregory Morse
 */
public class A181794 extends FilterSequence {

  /** Construct the sequence. */
  public A181794() {
    super(1, new A005843(), n -> {
      if (n.isZero()) {
        return false;
      }
      final long count = Functions.SIGMA0.l(n.divide2());
      return (count & 1) == 0 && n.mod(count) == 0;
    });
  }
}
