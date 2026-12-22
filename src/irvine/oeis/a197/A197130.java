package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A197130 Sum of reflection (or absolute) lengths of all elements in the Coxeter group of type B_n.
 * @author Gregory Morse
 */
public class A197130 extends LambdaSequence {

  /** Construct the sequence. */
  public A197130() {
    super(1, n -> {
      final Q value = new Q(Z.ONE.shiftLeft(n).multiply(Functions.FACTORIAL.z(n))).multiply(Rationals.SINGLETON.sum(1, n,
        k -> new Q(Z.valueOf(2).multiply(k).subtract(1), Z.valueOf(2).multiply(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
