package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275518 Number of simplices in corner-cut triangulation of the n-cube.
 * @author Gregory Morse
 */
public class A275518 extends LambdaSequence {

  /** Construct the sequence. */
  public A275518() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(2).pow(Z.valueOf(n).subtract(1)).add(1).subtract(Functions.FACTORIAL.z(n)))
        .add(new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(1, n,
        i -> new Q(Z.valueOf(2).pow(Z.valueOf(i).subtract(1)).subtract(1), Functions.FACTORIAL.z(i)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
