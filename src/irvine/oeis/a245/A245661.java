package irvine.oeis.a245;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245661 Number of p*pp-divisors of n where a p*pp-number is the product of a prime and perfect power (see A245303).
 * @author Gregory Morse
 */
public class A245661 extends LambdaSequence {

  /** Construct the sequence. */
  public A245661() {
    super(1, n -> {
      long count = 0;
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] primes = fs.toZArray();
      for (final Z d : fs.divisors()) {
        for (final Z p : primes) {
          if (d.equals(p) || (d.mod(p).isZero() && Predicates.POWER.is(d.divide(p)))) {
            ++count;
            break;
          }
        }
      }
      return Z.valueOf(count);
    });
  }
}
