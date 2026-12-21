package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334641 a(n) is the total number of down steps between the 3rd and 4th up steps in all 2-Dyck paths of length 3*n.
 * @author Gregory Morse
 */
public class A334641 extends LambdaSequence {

  /** Construct the sequence. */
  public A334641() {
    super(0, n -> {
      final Q value = (Z.valueOf(n).compareTo(Z.valueOf(2)) <= 0) ? new Q(Z.valueOf(0)) : new Q(Z.valueOf(2))
        .multiply(Rationals.SINGLETON.sum(1, 3, j -> new Q(Functions.BINOMIAL.z(Z.valueOf(3).multiply(j)
        .add(1), Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(j).multiply(3),
        Z.valueOf(n).subtract(j))), Z.valueOf(3).multiply(j).add(1).multiply(Z.valueOf(n).subtract(j)
        .add(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
