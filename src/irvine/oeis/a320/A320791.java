package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320791 Number of multisets of exactly six partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320791 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320791() {
    super(6, new A285229());
  }
}
