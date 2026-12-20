package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005231;

/**
 * A182292 Smallest odd number k such that is equal to the sum of its proper divisors greater than k^(1/n), or 0 if none exist.
 * @author Georg Fischer
 */
public class A182292 extends LambdaSequence {

  /** Construct the sequence. */
  public A182292() {
    super(2, n -> {
      // The omitted divisor 1 forces any solution to be abundant.
      final A005231 oddAbundant = new A005231();
      while (true) {
        final Z k = oddAbundant.next();
        final Z limit = k.root(n);
        Z sum = Z.ZERO;
        for (final Z d : Jaguar.factor(k).divisors()) {
          if (d.compareTo(limit) > 0 && !d.equals(k)) {
            sum = sum.add(d);
          }
        }
        if (sum.equals(k)) {
          return k;
        }
      }
    });
  }
}
