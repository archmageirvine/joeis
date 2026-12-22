package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229091 a(n) = ((-1)^n*(2^n-1) + Sum_{k&gt;=1} (k^n*(k^2+k-1)/(k+2)!))/exp(1).
 * @author Gregory Morse
 */
public class A229091 extends LambdaSequence {

  /** Construct the sequence. */
  public A229091() {
    super(1, n -> {
      final Q value = new Q(Functions.BELL.z(n).subtract(Functions.BELL.z(Z.valueOf(n).add(1))))
        .add(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(-1).pow(j))
        .multiply(new Q(Z.ONE.shiftLeft(j)).multiply(new Q(Z.valueOf(2).multiply(n).subtract(j).add(1),
        Z.valueOf(j).add(1))).subtract(1)).multiply(Functions.BELL.z(Z.valueOf(n).subtract(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
