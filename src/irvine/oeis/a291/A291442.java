package irvine.oeis.a291;

import irvine.math.graph.MatulaTree;
import irvine.oeis.MatulaBranchSequence;

/**
 * A291442 Matula-Goebel numbers of leaf-balanced trees.
 * @author Gregory Morse
 */
public class A291442 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A291442() {
    super(v -> v.children().stream().mapToLong(MatulaTree.Node::leaves).distinct().count() <= 1);
  }
}
