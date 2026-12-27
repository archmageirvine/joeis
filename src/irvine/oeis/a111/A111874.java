package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111874 The work performed by a partial function f:{1,...,n}-&gt;{1,...,n} is defined to be work(f)=sum(|i-f(i)|,i in dom(f)); a(n) is equal to sum(work(f)) where the sum is over all injective partial functions f:{1,...,n}-&gt;{1,...,n}.
 * @author Gregory Morse
 */
public class A111874 extends LambdaSequence {

  /** Construct the sequence. */
  public A111874() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).pow(3).subtract(n).multiply(Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(1).longValueExact(), k -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))
        .square().multiply(Functions.FACTORIAL.z(k)))), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
