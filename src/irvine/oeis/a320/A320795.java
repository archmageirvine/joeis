package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320795 Number of multisets of exactly ten partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320795 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320795() {
    super(10, new A285229());
  }
}
