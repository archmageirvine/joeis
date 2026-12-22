package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A262227 Eulerian numbers of type D, the complementary type.
 * @author Gregory Morse
 */
public class A262227 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A262227() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, Z.valueOf(k).add(1).longValueExact(), i -> Z.NEG_ONE
        .pow(Z.valueOf(k).subtract(i).add(1)).multiply(Z.valueOf(2).multiply(i).subtract(1).pow(n))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).subtract(i).add(1))))
        .subtract(Z.NEG_ONE.pow(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
