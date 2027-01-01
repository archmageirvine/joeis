package irvine.oeis.a094;

import irvine.oeis.DistinctSequence;

/**
 * A094426 Terms of A094302 without repetition.
 * @author Gregory Morse
 */
public class A094426 extends DistinctSequence {

  /** Construct the sequence. */
  public A094426() {
    super(1, new A094302());
  }
}
