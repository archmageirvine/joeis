package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000272;
import irvine.oeis.a014.A014501;

/**
 * A099717 Consider the family of multigraphs enriched by the species of trees. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A099717 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099717() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014501()), egf(new A000272()));
  }
}
