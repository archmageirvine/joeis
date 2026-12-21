package irvine.oeis.a144;

import irvine.oeis.PermutationFixedPoints;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144088 T(n,k) is the number of partial bijections (or subpermutations) of an n-element set with exactly k fixed points.
 * @author Gregory Morse
 */
public class A144088 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144088() {
    super(0, PermutationFixedPoints::partial);
  }
}
