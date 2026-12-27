package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365664 Expansion of Sum_{0&lt;i&lt;j&lt;k&lt;l} q^(i+j+k+l)/( (1-q^i)*(1-q^j)*(1-q^k)*(1-q^l) )^2.
 * @author Gregory Morse
 */
public class A365664 extends LambdaSequence {

  /** Construct the sequence. */
  public A365664() {
    super(10, n -> {
      final Q value = new Q(Functions.SIGMA.z(7, Z.valueOf(n)).multiply(5).subtract(Z.valueOf(126).multiply(n)
        .subtract(441).multiply(Functions.SIGMA.z(5, Z.valueOf(n)))).add(Z.valueOf(n).square()
        .multiply(756).subtract(Z.valueOf(4410).multiply(n)).add(4935).multiply(Functions.SIGMA.z(3,
        Z.valueOf(n)))).subtract(Z.valueOf(n).pow(3).multiply(840).subtract(Z.valueOf(n).square()
        .multiply(5880)).add(Z.valueOf(9870).multiply(n)).subtract(3229)
        .multiply(Functions.SIGMA1.z(Z.valueOf(n)))), 967680);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
