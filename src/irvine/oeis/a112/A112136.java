package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112136 First differences of A112066.
 * @author Gregory Morse
 */
public class A112136 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112136() {
    super(1, new A112066());
  }
}
