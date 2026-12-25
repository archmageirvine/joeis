package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A198329 The Matula-Goebel number of the rooted tree obtained from the rooted tree with Matula-Goebel number n after removing the vertices of degree one, together with their incident edges.
 * @author Gregory Morse
 */
public class A198329 extends LambdaSequence {

  /** Construct the sequence. */
  public A198329() {
    super(1, n -> MatulaTreeRows.prune(new MatulaTree(n).root()));
  }
}
