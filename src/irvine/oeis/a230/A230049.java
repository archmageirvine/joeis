package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A230049 Triangle such that the g.f. of column k equals 1/(1-x)^(k^3) for k&gt;=0, as read by rows.
 * @author Gregory Morse
 */
public class A230049 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A230049() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k).pow(3).add(n).subtract(k).subtract(1), Z.valueOf(n).subtract(k)));
  }
}
