package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217901 O.g.f.: Sum_{n&gt;=0} 2*n^n * (n+2)^(n-1) * exp(-n*(n+2)*x) * x^n / n!.
 * @author Gregory Morse
 */
public class A217901 extends LambdaSequence {

  /** Construct the sequence. */
  public A217901() {
    super(0, n -> n == 0 ? Z.ONE : Integers.SINGLETON.sum(1, n, k -> Z.valueOf(k).pow(n)
      .multiply(Z.valueOf(k + 2).pow(n - 1)).multiply(Binomial.binomial(n, k)).multiply(Z.NEG_ONE.pow(n - k)))
      .multiply2().divide(Functions.FACTORIAL.z(n)));
  }
}
