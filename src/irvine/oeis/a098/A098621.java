package irvine.oeis.a098;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000110;
import irvine.oeis.a014.A014501;

/**
 * A098621 Consider the family of multigraphs enriched by the species of partitions. Sequence gives number of those multigraphs with n loops and edges.
 * @author Gregory Morse
 */
public class A098621 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A098621() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014501()), egf(new A000110()));
  }
}
