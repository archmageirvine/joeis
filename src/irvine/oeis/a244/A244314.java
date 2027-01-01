package irvine.oeis.a244;

import irvine.oeis.FilterPositionSequence;

/**
 * A244314 Nonnegative integers m such that the Semigreedy Catalan representation A244159(m) contains at least one zero.
 * @author Gregory Morse
 */
public class A244314 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A244314() {
    super(0, 0, new A244159(), n -> n.toString().indexOf('0') >= 0);
  }
}
