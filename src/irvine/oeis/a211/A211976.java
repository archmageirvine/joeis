package irvine.oeis.a211;

import irvine.oeis.DifferenceSequence;

/**
 * A211976 First differences of the E-toothpick sequence A211964.
 * @author Gregory Morse
 */
public class A211976 extends DifferenceSequence {

  /** Construct the sequence. */
  public A211976() {
    super(1, new A211964());
  }
}
