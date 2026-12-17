package irvine.oeis.a206;

import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;

/**
 * A206497 The symmetry factor of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206497 extends LambdaSequence {

  /** Construct the sequence. */
  public A206497() {
    super(1, n -> new MatulaTree(n).symmetryFactor());
  }
}
