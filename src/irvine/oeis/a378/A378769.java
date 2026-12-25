package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A378769 Intersection of A375055 and A376936.
 * @author Gregory Morse
 */
public class A378769 extends FilterSequence {

  private static boolean accept(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    if (primes.length < 3) {
      return false;
    }
    int count = 0;
    for (final Z p : primes) {
      if (fs.getExponent(p) > 2 && ++count == 2) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A378769() {
    super(1, new A001694(), A378769::accept);
  }
}
