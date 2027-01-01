package irvine.oeis.a097;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A097751 Least integer with same "mod 4 prime signature" as n.
 * @author Gregory Morse
 */
public class A097751 extends LambdaSequence {

  /** Construct the sequence. */
  public A097751() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z result = Z.ONE.shiftLeft(fs.getExponent(Z.TWO));
      final Fast primes = new Fast();
      for (int r = 1; r <= 3; r += 2) {
        final int residue = r;
        final int[] e = Arrays.stream(fs.toZArray()).filter(p -> p.mod(4) == residue).mapToInt(fs::getExponent).sorted().toArray();
        long q = 2;
        for (int k = e.length - 1; k >= 0; --k) {
          do {
            q = primes.nextPrime(q);
          } while (q % 4 != r);
          result = result.multiply(Z.valueOf(q).pow(e[k]));
        }
      }
      return result;
    });
  }
}
