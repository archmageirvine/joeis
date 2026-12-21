package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A188286 (Signless) coefficient of x^k in the admittance polynomial of the connected antiregular graph A_n.
 * @author Gregory Morse
 */
public class A188286 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A188286() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(n).equals(Z.valueOf(0)) && Z.valueOf(k).equals(Z.valueOf(0))) ? new Q(Z.valueOf(1)) : ((Z.valueOf(n).equals(Z.valueOf(0)) && (Z.valueOf(k).compareTo(Z.valueOf(0)) > 0)) ? new Q(Z.valueOf(0)) : Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), j -> new Q(Functions.STIRLING1.z(Z.valueOf(n).add(1), Z.valueOf(j).add(1)).abs().multiply(Z.NEG_ONE.pow(Z.valueOf(k).add(j).subtract(1)))).divide(new Q(new Q(n, 2).ceiling()).pow(Z.valueOf(k).subtract(j).longValueExact()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
