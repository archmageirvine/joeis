package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedThinningTrees;

/**
 * A124500 Number of 1-2-3-4-5 trees with n edges and with thinning limbs. A 1-2-3-4-5 tree is an ordered tree with vertices of outdegree at most 5. A rooted tree with thinning limbs is such that if a node has k children, all its children have at most k children.
 * @author Gregory Morse
 */
public class A124500 extends LambdaSequence {

  /** Construct the sequence. */
  public A124500() {
    super(0, new OrderedThinningTrees(5)::total);
  }
}
