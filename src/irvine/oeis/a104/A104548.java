package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104548 Triangle read by rows giving coefficients of Bessel polynomial p_n(x).
 * @author Gregory Morse
 */
public class A104548 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104548() {
    super(0, 0, 0, (n, k) -> (Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.ZERO) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(k).subtract(1))), Z.ONE.shiftLeft(k).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1))))).toZ());
  }
}
