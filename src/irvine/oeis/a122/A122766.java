package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A122766 Triangle read by rows: let p(n, x) = x*p(n-1, x) - p(n-2, x), then T(n, x) = d^2/dx^2 (p(n, x)).
 * @author Gregory Morse
 */
public class A122766 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A122766() {
    super(1, 1, 1, (n, k) -> Z.NEG_ONE.pow(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(1), Z.TWO)).multiply(2).multiply(Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.TWO)).multiply(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k).add(2), 2).floor(), Z.valueOf(k).add(1))));
  }
}
