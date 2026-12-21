package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320793 Number of multisets of exactly eight partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320793 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320793() {
    super(8, new A285229());
  }
}
