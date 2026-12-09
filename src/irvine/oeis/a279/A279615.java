package irvine.oeis.a279;

import irvine.oeis.PartialSumSequence;

/**
 * A279615 Partial sums of A279315.
 * @author Gregory Morse
 */
public class A279615 extends PartialSumSequence {

  /** Construct the sequence. */
  public A279615() {
    super(1, new A279315());
  }
}
