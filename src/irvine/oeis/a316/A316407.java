package irvine.oeis.a316;

import irvine.oeis.MultisetComponentColumn;
import irvine.oeis.a292.A292506;

/**
 * A316407 Number of multisets of exactly six nonempty binary words with a total of n letters such that no word has a majority of 0's.
 * @author Gregory Morse
 */
public class A316407 extends MultisetComponentColumn {

  /** Construct the sequence. */
  public A316407() {
    super(6, new A292506());
  }
}
