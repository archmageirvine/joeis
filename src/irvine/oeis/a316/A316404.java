package irvine.oeis.a316;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a292.A292506;

/**
 * A316404 Number of multisets of exactly three nonempty binary words with a total of n letters such that no word has a majority of 0's.
 * @author Gregory Morse
 */
public class A316404 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A316404() {
    super(3, new A292506());
  }
}
