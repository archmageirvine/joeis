package irvine.oeis.a335;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A335049 The prime factorization of a(n) corresponds to the left diagonal of the XOR-triangle built from prime factorization of n, with 2-adic valuation of a(n) given by last row.
 * @author Gregory Morse
 */
public class A335049 extends LambdaSequence {

  /** Construct the sequence. */
  public A335049() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] primes = fs.toZArray();
      final int m = n == 1 ? 0 : Functions.PRIME_PI.i(primes[primes.length - 1]);
      final int[] e = new int[m];
      for (final Z p : primes) {
        e[m - Functions.PRIME_PI.i(p)] = fs.getExponent(p);
      }
      Z result = Z.ONE;
      for (int i = m; i > 0; --i) {
        result = result.multiply(Functions.PRIME.z(i).pow(e[0]));
        for (int k = 1; k < i; ++k) {
          e[k - 1] ^= e[k];
        }
      }
      return result;
    });
  }
}
