package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156141 Triangle T(n,k) = A008517(n,k+1)+A008517(n,n+1-k) read by rows.
 * @author Gregory Morse
 */
public class A156141 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156141() {
    super(0, 0, 0, (n, k) -> n == 0 ? Z.TWO : Functions.EULERIAN2.z(n, k).add(Functions.EULERIAN2.z(n, n - k)));
  }
}
