package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A184167 Irregular triangle read by rows: T(n,k) is the number of vertices having escape distance k&gt;=0  in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184167 extends A182907 {

  /** Construct the sequence. */
  public A184167() {
    super(1, t -> histogram(0, t.nodes().mapToInt(MatulaTree.Node::escape)));
  }
}
