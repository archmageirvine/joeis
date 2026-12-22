package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A172090 Triangle T(n, k) = f(n-k) + f(k) - f(n), where f(n) = -3*n with f(0) = 1, f(1) = -2, read by rows.
 * @author Gregory Morse
 */
public class A172090 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A172090() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(n).compareTo(Z.THREE) < 0) ? Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)) : ((Z.valueOf(n).equals(Z.THREE) || (Z.valueOf(k)
        .compareTo(Z.TWO) < 0) || (Z.valueOf(k).compareTo(Z.valueOf(n)
        .subtract(2)) > 0)) ? Z.ONE : Z.ZERO));
  }
}
