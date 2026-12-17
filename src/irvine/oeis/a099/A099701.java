package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a006.A006125;
import irvine.oeis.a014.A014501;

/**
 * A099701 Consider the family of multigraphs enriched by the species of simple graphs. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A099701 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099701() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014501()), egf(new A006125()));
  }
}
