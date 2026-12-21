package irvine.oeis.a328;

import irvine.oeis.DifferenceSequence;

/**
 * A328049 First differences of A328047.
 * @author Gregory Morse
 */
public class A328049 extends DifferenceSequence {

  /** Construct the sequence. */
  public A328049() {
    super(1, new A328047());
  }
}
