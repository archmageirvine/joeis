package irvine.oeis.a259;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A259569 Triangle T(n,k) read by rows, where T(n,k) is the number of k-dimensional faces of the polytope that is the convex hull of all permutations of the list (0,1,...,1,2), where there are n - 1 ones, for n &gt; 0. T(0,0) is 1.
 * @author Gregory Morse
 */
public class A259569 extends LambdaTriangle {

  /** Construct the sequence. */
  public A259569() {
    super(0, (n, k) -> n.equals(k) ? Z.ONE : Binomial.binomial(n + 1, k + 2).multiply(Z.FOUR.shiftLeft(k).subtract(2)));
  }
}
