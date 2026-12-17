package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a001.A001761;
import irvine.oeis.a014.A014507;

/**
 * A098344 Consider the family of multigraphs enriched by the species of binary arborescences. Sequence gives number of those multigraphs with n loops and arcs.
 * @author Gregory Morse
 */
public class A098344 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098344() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014507()), egf(new A001761()));
  }
}
