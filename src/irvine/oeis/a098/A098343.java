package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a001.A001761;
import irvine.oeis.a014.A014501;

/**
 * A098343 Consider the family of multigraphs enriched by the species of binary arborescences. Sequence gives number of those multigraphs with n edges and loops.
 * @author Gregory Morse
 */
public class A098343 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098343() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014501()), egf(new A001761()));
  }
}
