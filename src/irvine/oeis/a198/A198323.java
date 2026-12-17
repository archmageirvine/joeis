package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A198323 Matula-Goebel number of rooted trees that have only vertices of degree 1 and of maximal degree.
 * @author Gregory Morse
 */
public class A198323 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A198323() {
    super(1, 1, n -> new MatulaTree(n).nodes().mapToInt(MatulaTree.Node::degree).filter(k -> k > 1).distinct().count() <= 1);
  }
}
