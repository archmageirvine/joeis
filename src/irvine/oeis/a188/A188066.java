package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A188066 Triangle read by rows: Bell polynomial of the second kind B(n,k) with argument vector (7, 42, 210, 840, 2520, 5040, 5040).
 * @author Gregory Morse
 */
public class A188066 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A188066() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(k)).multiply(Integers.SINGLETON.sum(0, k,
        j -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(7)
        .multiply(j), Z.valueOf(n))).multiply(Z.NEG_ONE.pow(Z.valueOf(k).subtract(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
