package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a014.A014501;

/**
 * A098637 Consider the family of multigraphs enriched by the species of odd sets. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A098637 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098637() {
    super(0, "[1]", "x,sinh,B", 0, 1, 1, 1, egf(new A014501()));
  }
}
