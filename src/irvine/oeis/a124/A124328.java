package irvine.oeis.a124;

import irvine.oeis.OrderedThinningTrees;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A124328 Triangle read by rows: T(n,k) is the number of ordered trees with n edges, with thinning limbs and with root of degree k (1&lt;=k&lt;=n). An ordered tree with thinning limbs is such that if a node has k children, all its children have at most k children.
 * @author Gregory Morse
 */
public class A124328 extends LambdaTriangle {

  /** Construct the sequence. */
  public A124328() {
    super(1, 1, 1, new OrderedThinningTrees()::count);
  }
}
