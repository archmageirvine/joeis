package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328328 Unitary admirable numbers: numbers k such that there is a proper unitary divisor d of k such that usigma(k) - 2d = 2k, where usigma is the sum of unitary divisors function (A034448).
 * @author Gregory Morse
 */
public class A328328 extends FilterSequence {

  /** Construct the sequence. */
  public A328328() {
    super(1, new A000027(), k -> {
      final Z diff = Functions.USIGMA1.z(k).subtract(k.multiply2());
      if (diff.signum() <= 0 || diff.isOdd()) {
        return false;
      }
      final Z d = diff.divide2();
      return d.compareTo(k) < 0 && k.mod(d).isZero() && d.gcd(k.divide(d)).equals(Z.ONE);
    });
  }
}
