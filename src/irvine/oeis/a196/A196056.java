package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A196056 Triangle read by rows: T(n,k) is the number of nodes at level k&gt;=1 of the rooted tree having Matula-Goebel number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A196056 extends A182907 {

  /** Construct the sequence. */
  public A196056() {
    super(2, t -> histogram(1, t.nodes().skip(1).mapToInt(MatulaTree.Node::level)));
  }
}
