package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A131779 Triangle read by rows: T(n,k) = 2*A065941(n-1,k-1) - (-1)^(n+k).
 * @author Gregory Morse
 */
public class A131779 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A131779() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(1).subtract(new Q(k, 2).floor()), new Q(Z.valueOf(k).subtract(1), 2).floor()).multiply(2).subtract(Z.NEG_ONE.pow(Z.valueOf(n).add(k))));
  }
}
