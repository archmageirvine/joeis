package irvine.oeis.a316;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a292.A292506;

/**
 * A316403 Number of multisets of exactly two nonempty binary words with a total of n letters such that no word has a majority of 0's.
 * @author Gregory Morse
 */
public class A316403 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A316403() {
    super(2, new A292506());
  }
}
