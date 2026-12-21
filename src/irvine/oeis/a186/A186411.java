package irvine.oeis.a186;

import irvine.oeis.DifferenceSequence;

/**
 * A186411 First differences of A186410.
 * @author Gregory Morse
 */
public class A186411 extends DifferenceSequence {

  /** Construct the sequence. */
  public A186411() {
    super(0, new A186410().prepend(0));
  }
}
