package irvine.oeis.a257;

import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A257539 The smallest of the Matula numbers of the rooted trees that are isomorphic as trees to the rooted tree with Matula number n.
 * @author Gregory Morse
 */
public class A257539 extends LambdaSequence {

  /** Construct the sequence. */
  public A257539() {
    super(1, n -> MatulaTreeRows.reroot(new MatulaTree(n)).get(0));
  }
}
