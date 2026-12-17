package irvine.oeis.a228;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A228732 Number of independent subsets in the rooted tree with Matula-Goebel number n that do not contain the root.
 * @author Gregory Morse
 */
public class A228732 extends LambdaSequence {

  /** Construct the sequence. */
  public A228732() {
    super(1, n -> MatulaTreePolynomial.INDEPENDENT.total(n, false));
  }
}
