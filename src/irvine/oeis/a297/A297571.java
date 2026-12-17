package irvine.oeis.a297;

import irvine.math.graph.MatulaTree;
import irvine.oeis.MatulaBranchSequence;

/**
 * A297571 Matula-Goebel numbers of fully unbalanced rooted trees.
 * @author Gregory Morse
 */
public class A297571 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A297571() {
    super(v -> v.children().stream().mapToInt(MatulaTree.Node::size).distinct().count() == v.outdegree());
  }
}
