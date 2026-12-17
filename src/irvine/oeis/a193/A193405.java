package irvine.oeis.a193;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.FilterNumberSequence;

/**
 * A193405 The Matula numbers of the rooted trees that have a perfect matching.
 * @author Gregory Morse
 */
public class A193405 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A193405() {
    super(1, 1, n -> 2 * MatulaTreePolynomial.MATCHING.polynomial(n).degree() == new MatulaTree(n).size());
  }
}
