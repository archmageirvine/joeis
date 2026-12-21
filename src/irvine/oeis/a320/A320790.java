package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320790 Number of multisets of exactly five partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320790 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320790() {
    super(5, new A285229());
  }
}
