package irvine.oeis.a112;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A112569 Antidiagonal sums of square table A112564 of generalized Flavius Josephus sieves.
 * @author Gregory Morse
 */
public class A112569 extends RowSumSequence {

  /** Construct the sequence. */
  public A112569() {
    super(1, new A112564());
  }
}
