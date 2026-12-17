package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000079;
import irvine.oeis.a014.A014501;

/**
 * A098629 Consider the family of multigraphs enriched by the species of parts. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A098629 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098629() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014501()), egf(new A000079()));
  }
}
