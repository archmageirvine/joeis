package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374930 Expansion of Sum_{1&lt;=i&lt;=j&lt;=k} q^(i+j+k)/( (1-q^i)*(1-q^j)*(1-q^k) )^2.
 * @author Gregory Morse
 */
public class A374930 extends LambdaSequence {

  /** Construct the sequence. */
  public A374930() {
    super(3, n -> {
      final Q value = new Q(Functions.SIGMA.z(5, Z.valueOf(n)).multiply(31).subtract(Z.valueOf(n).add(1).multiply(70)
        .multiply(Functions.SIGMA.z(3, Z.valueOf(n)))).add(Z.valueOf(n).square().multiply(40)
        .add(Z.valueOf(60).multiply(n)).add(9).multiply(Functions.SIGMA1.z(Z.valueOf(n)))), 1920);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
