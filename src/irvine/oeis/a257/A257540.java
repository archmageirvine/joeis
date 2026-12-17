package irvine.oeis.a257;

import irvine.math.graph.MatulaTree;
import irvine.oeis.a182.A182907;

/**
 * A257540 Irregular triangle read by rows: row n (n&gt;=2) contains the degrees of the level 1 vertices of the rooted tree having Matula-Goebel number n; row 1: 0.
 * @author Gregory Morse
 */
public class A257540 extends A182907 {

  /** Construct the sequence. */
  public A257540() {
    super(1, t -> t.size() == 1 ? new long[] {0} : t.root().children().stream().mapToLong(MatulaTree.Node::degree).sorted().toArray());
  }
}
