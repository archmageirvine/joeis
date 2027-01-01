package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328194 Maximum length of a divisibility chain of consecutive nontrivial divisors of n (greater than 1 and less than n).
 * @author Gregory Morse
 */
public class A328194 extends LambdaSequence {

  /** Construct the sequence. */
  public A328194() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      int run = 0;
      int best = 0;
      for (int k = 1; k < d.length - 1; ++k) {
        run = d[k].mod(d[k - 1]).isZero() ? run + 1 : 1;
        best = Math.max(best, run);
      }
      return Z.valueOf(best);
    });
  }
}
