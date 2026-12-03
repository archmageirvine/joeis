package irvine.oeis.a174;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065363;

/**
 * A174659 Numbers whose balanced ternary representation has more positive trits than negative trits.
 * @author Gregory Morse
 */
public class A174659 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A174659() {
    super(1, 0, new A065363(), POSITIVE);
  }
}
