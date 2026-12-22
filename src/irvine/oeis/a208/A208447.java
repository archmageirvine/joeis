package irvine.oeis.a208;

import irvine.oeis.TableauShapeMoments;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A208447 Sum of the k-th powers of the numbers of standard Young tableaux over all partitions of n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A208447 extends LambdaTriangle {

  /** Construct the sequence. */
  public A208447() {
    super(0, (n, k) -> TableauShapeMoments.a(k, n - k));
  }
}
