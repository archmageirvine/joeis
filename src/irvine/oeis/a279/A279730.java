package irvine.oeis.a279;

import irvine.oeis.PartialSumSequence;

/**
 * A279730 Partial sums of A279729.
 * @author Gregory Morse
 */
public class A279730 extends PartialSumSequence {

  /** Construct the sequence. */
  public A279730() {
    super(1, new A279729());
  }
}
