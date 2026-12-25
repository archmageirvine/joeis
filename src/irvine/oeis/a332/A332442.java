package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A332442 Triangle read by rows, T(n,k) is the number of regular triangles of length k (in some length unit), for k from {1, 2, ... , n}, in a matchstick arrangement with enclosing triangle of length n, but only triangles with orientation opposite to the enclosing triangle are counted.
 * @author Gregory Morse
 */
public class A332442 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A332442() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).compareTo(new Q(n, 2).floor()) <= 0 ? Functions.BINOMIAL.z(Z.valueOf(n).subtract(Z.TWO.multiply(k)).add(2), Z.TWO) : Z.ZERO);
  }
}
