package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a001.A001761;
import irvine.oeis.a014.A014505;

/**
 * A098345 Consider the family of multigraphs enriched by the species of binary arborescences. Sequence gives number of those multigraphs with n arcs.
 * @author Gregory Morse
 */
public class A098345 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098345() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014505()), egf(new A001761()));
  }
}
