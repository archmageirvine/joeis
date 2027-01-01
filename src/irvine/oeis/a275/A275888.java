package irvine.oeis.a275;

import irvine.oeis.DifferenceSequence;

/**
 * A275888 First differences of A275884.
 * @author Gregory Morse
 */
public class A275888 extends DifferenceSequence {

  /** Construct the sequence. */
  public A275888() {
    super(1, new A275884());
  }
}
