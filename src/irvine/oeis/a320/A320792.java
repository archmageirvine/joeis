package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320792 Number of multisets of exactly seven partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320792 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320792() {
    super(7, new A285229());
  }
}
