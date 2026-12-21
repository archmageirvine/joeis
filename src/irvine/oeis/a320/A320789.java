package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320789 Number of multisets of exactly four partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320789 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320789() {
    super(4, new A285229());
  }
}
