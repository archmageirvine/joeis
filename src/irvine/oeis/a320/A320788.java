package irvine.oeis.a320;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a285.A285229;

/**
 * A320788 Number of multisets of exactly three partitions of positive integers into distinct parts with total sum of parts equal to n.
 * @author Gregory Morse
 */
public class A320788 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A320788() {
    super(3, new A285229());
  }
}
