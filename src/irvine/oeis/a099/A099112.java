package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099112 Number of rhombus tilings of a hexagon with all sides of length 2n which contain the rhombus above and next to the center of the hexagon.
 * @author Gregory Morse
 */
public class A099112 extends LambdaSequence {

  /** Construct the sequence. */
  public A099112() {
    super(1, n -> {
      final Q value = new Q(1, 3).subtract(new Q(1, 12).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n),
        Z.valueOf(n)).pow(3)).divide(Functions.BINOMIAL.z(Z.valueOf(6).multiply(n), Z.valueOf(3)
        .multiply(n)))).multiply(Rationals.SINGLETON.product(1, Z.valueOf(2).multiply(n).longValueExact(),
        i -> Rationals.SINGLETON.product(1, Z.valueOf(2).multiply(n).longValueExact(),
        j -> Rationals.SINGLETON.product(1, Z.valueOf(2).multiply(n).longValueExact(),
        k -> new Q(Z.valueOf(i).add(j).add(k).subtract(1), Z.valueOf(i).add(j).add(k).subtract(2))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
