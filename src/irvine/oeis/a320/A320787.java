package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320787 Number of multisets of exactly two partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320787 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320787() {
    super(2, new A285229());
  }
}
