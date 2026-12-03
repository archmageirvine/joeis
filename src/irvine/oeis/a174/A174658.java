package irvine.oeis.a174;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065363;

/**
 * A174658 Balanced ternary numbers with equal count of negative trits and positive trits.
 * @author Gregory Morse
 */
public class A174658 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A174658() {
    super(1, 0, new A065363(), ZERO);
  }
}
