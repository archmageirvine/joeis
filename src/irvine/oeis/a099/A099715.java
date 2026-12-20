package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000169;
import irvine.oeis.a014.A014505;

/**
 * A099715 Consider the family of multigraphs enriched by the species of arborescences. Sequence gives number of those multigraphs with n arcs.
 * @author Gregory Morse
 */
public class A099715 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099715() {
    super(0, "[1]", "x,C,B", 0, 1, 1, 1, egf(new A014505()), egf(new A000169()));
  }
}
