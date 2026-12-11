package irvine.oeis.a298;

import irvine.oeis.RootedTreeDegreeCounts.Uniform;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A298426 Regular triangle where T(n,k) is number of k-ary rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A298426 extends LambdaTriangle {

  /** Construct the sequence. */
  public A298426() {
    super(1, 1, 0, new Uniform()::count);
  }
}
