package irvine.oeis.a214;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A214573 Irregular triangle read by rows: the (n,k)-entry is the number of vertices with Strahler number k in the rooted tree with Matula-Goebel number n (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A214573 extends A182907 {

  /** Construct the sequence. */
  public A214573() {
    super(1, t -> histogram(1, t.nodes().mapToInt(MatulaTree.Node::strahler)));
  }
}
