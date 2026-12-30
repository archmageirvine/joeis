package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A285730 Square array: If A001222(n) &lt; k, then A(n,k) = n, otherwise A(n,k) = product of k largest prime factors of n (taken with multiplicity), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A285730 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A285730() {
    super(1, (n, k) -> {
      long m = n;
      for (int j = 0; j < k && m > 1; ++j) {
        m /= Functions.GPF.l(m);
      }
      return Z.valueOf(n / m);
    });
  }
}
