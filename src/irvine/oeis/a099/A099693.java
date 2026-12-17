package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a014.A014501;

/**
 * A099693 Consider the family of multigraphs enriched by the species of directed sets. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A099693 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099693() {
    super(0, "[1],[2,1]", "2,x,exp,*,p1,-,B", 0, 1, 1, 1, egf(new A014501()));
  }
}
