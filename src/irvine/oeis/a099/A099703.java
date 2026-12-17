package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a006.A006125;
import irvine.oeis.a014.A014505;

/**
 * A099703 Consider the family of multigraphs enriched by the species of simple graphs. Sequence gives number of those multigraphs with n arcs.
 * @author Gregory Morse
 */
public class A099703 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099703() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014505()), egf(new A006125()));
  }
}
