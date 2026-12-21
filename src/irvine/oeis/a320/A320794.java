package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320794 Number of multisets of exactly nine partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320794 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320794() {
    super(9, new A285229());
  }
}
