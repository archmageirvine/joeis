package irvine.oeis.a132;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132065 a(n) = Sum_{k=1 to d(n)} C(d(n)-1, k-1) d_k, where d(n) is the number of divisors of n and d_k is the k-th divisor of n.
 * @author Gregory Morse
 */
public class A132065 extends LambdaSequence {

  /** Construct the sequence. */
  public A132065() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      for (int k = 0; k < d.length; ++k) {
        sum = sum.add(Binomial.binomial(d.length - 1, k).multiply(d[k]));
      }
      return sum;
    });
  }
}
