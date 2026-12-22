package irvine.oeis.a383;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a377.A377090;

/**
 * A383444 First differences of A377090.
 * @author Gregory Morse
 */
public class A383444 extends DifferenceSequence {

  /** Construct the sequence. */
  public A383444() {
    super(0, new A377090());
  }
}
