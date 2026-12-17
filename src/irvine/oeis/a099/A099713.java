package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000169;
import irvine.oeis.a014.A014501;

/**
 * A099713 Consider the family of multigraphs enriched by the species of arborescences. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A099713 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099713() {
    super(0, "[1]", "x,C,B", 0, 1, 1, 1, egf(new A014501()), egf(new A000169()));
  }
}
