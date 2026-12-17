package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A212624 Number of vertices in all independent vertex subsets of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212624 extends LambdaSequence {

  /** Construct the sequence. */
  public A212624() {
    super(1, n -> MatulaTreePolynomial.INDEPENDENT.totalSize(n));
  }
}
