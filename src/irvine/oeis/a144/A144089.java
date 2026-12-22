package irvine.oeis.a144;

import irvine.oeis.PermutationFixedPoints;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144089 T(n,k) is the number of partial bijections (or subpermutations) of an n-element set of height k (height(alpha) = |Im(alpha)|) and without fixed points.
 * @author Gregory Morse
 */
public class A144089 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144089() {
    super(0, (n, k) -> PermutationFixedPoints.partialRank(n, k, 0));
  }
}
