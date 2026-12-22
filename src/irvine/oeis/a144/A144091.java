package irvine.oeis.a144;

import irvine.oeis.PermutationFixedPoints;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144091 T(n,k) is the number of partial bijections (or subpermutations) of an n-element set of height k (height(alpha) = |Im(alpha)|) and with exactly 2 fixed points.
 * @author Gregory Morse
 */
public class A144091 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144091() {
    super(2, 2, 2, (n, k) -> PermutationFixedPoints.partialRank(n, k, 2));
  }
}
