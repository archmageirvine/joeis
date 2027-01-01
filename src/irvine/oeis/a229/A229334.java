package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229334 Product of numbers of elements of nonempty subsets of divisors of n.
 * @author Gregory Morse
 */
public class A229334 extends LambdaSequence {

  /** Construct the sequence. */
  public A229334() {
    super(1, n -> {
      final int tau = Functions.SIGMA0.i(n);
      Z res = Z.ONE;
      for (int k = 2; k <= tau; ++k) {
        res = res.multiply(Z.valueOf(k).pow(Binomial.binomial(tau, k)));
      }
      return res;
    });
  }
}
