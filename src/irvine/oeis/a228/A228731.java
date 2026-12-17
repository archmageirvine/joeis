package irvine.oeis.a228;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A228731 Number of independent subsets in the rooted tree with Matula-Goebel number n that contain the root.
 * @author Gregory Morse
 */
public class A228731 extends LambdaSequence {

  /** Construct the sequence. */
  public A228731() {
    super(1, n -> MatulaTreePolynomial.INDEPENDENT.total(n, true));
  }
}
