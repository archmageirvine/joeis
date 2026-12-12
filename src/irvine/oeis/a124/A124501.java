package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedThinningTrees;

/**
 * A124501 Number of 1-2-3-4-5-6 trees with n edges and with thinning limbs. A 1-2-3-4-5-6 tree is an ordered tree with vertices of outdegree at most 6. A rooted tree with thinning limbs is such that if a node has k children, all its children have at most k children.
 * @author Gregory Morse
 */
public class A124501 extends LambdaSequence {

  /** Construct the sequence. */
  public A124501() {
    super(0, new OrderedThinningTrees(6)::total);
  }
}
