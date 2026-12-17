package irvine.oeis.a193;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A193404 Number of matchings (independent edge subsets) in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A193404 extends LambdaSequence {

  /** Construct the sequence. */
  public A193404() {
    super(1, n -> MatulaTreePolynomial.MATCHING.total(n));
  }
}
