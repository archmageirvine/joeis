package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A184154 Triangle read by rows: T(n,k) is the number of leaves at level k&gt;=1 of the rooted tree having Matula-Goebel number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A184154 extends A182907 {

  /** Construct the sequence. */
  public A184154() {
    super(2, t -> histogram(1, t.nodes().filter(MatulaTree.Node::isLeaf).mapToInt(MatulaTree.Node::level)));
  }
}
