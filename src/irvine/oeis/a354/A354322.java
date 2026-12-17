package irvine.oeis.a354;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A354322 Irregular triangle read by rows where row n lists the distinct Matula-Goebel numbers of terminal subtrees occurring in the tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A354322 extends A182907 {

  /** Construct the sequence. */
  public A354322() {
    super(1, t -> t.nodes().mapToLong(MatulaTree.Node::number).distinct().sorted().toArray());
  }
}
