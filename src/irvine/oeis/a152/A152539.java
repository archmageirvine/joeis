package irvine.oeis.a152;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a146.A146538;

/**
 * A152539 Partial sum of A146538.
 * @author Gregory Morse
 */
public class A152539 extends PartialSumSequence {

  /** Construct the sequence. */
  public A152539() {
    super(1, new A146538());
  }
}
