package irvine.oeis.a174;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065363;

/**
 * A174657 Balanced ternary numbers with more negative trits than positive trits.
 * @author Gregory Morse
 */
public class A174657 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A174657() {
    super(1, 0, new A065363(), NEGATIVE);
  }
}
