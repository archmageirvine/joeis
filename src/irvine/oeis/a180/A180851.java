package irvine.oeis.a180;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A180851 Sum of increasing powers of divisors: a(n) = Sum_{i=1..q} d(i)^i where d(1) &lt; d(2) &lt; ... &lt; d(q) are the divisors of n.
 * @author Gregory Morse
 */
public class A180851 extends LambdaSequence {

  /** Construct the sequence. */
  public A180851() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      for (int k = 0; k < d.length; ++k) {
        sum = sum.add(d[k].pow(k + 1));
      }
      return sum;
    });
  }
}
