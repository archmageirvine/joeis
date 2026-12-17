package irvine.oeis.a193;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.FilterNumberSequence;

/**
 * A193406 The Matula numbers of the rooted trees that have no perfect matchings.
 * @author Gregory Morse
 */
public class A193406 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A193406() {
    super(1, 1, n -> 2 * MatulaTreePolynomial.MATCHING.polynomial(n).degree() != new MatulaTree(n).size());
  }
}
