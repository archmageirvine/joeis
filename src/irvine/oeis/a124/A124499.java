package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedThinningTrees;

/**
 * A124499 Number of 1-2-3-4 trees with n edges and with thinning limbs. A 1-2-3-4 tree is an ordered tree with vertices of outdegree at most 4. A rooted tree with thinning limbs is such that if a node has k children, all its children have at most k children.
 * @author Gregory Morse
 */
public class A124499 extends LambdaSequence {

  /** Construct the sequence. */
  public A124499() {
    super(0, new OrderedThinningTrees(4)::total);
  }
}
