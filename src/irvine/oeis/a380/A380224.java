package irvine.oeis.a380;

import irvine.oeis.SquareDistanceLocalSequence;

/**
 * A380224 Terms b(k) (for k &gt; 0, and in order of appearance) such that both |b(k) - b(k-1)| and |b(k+1) - b(k)| are greater than 1, where b is A377091.
 * are greater than 1, where b is A377091.
 * @author Gregory Morse
 */
public class A380224 extends SquareDistanceLocalSequence {

  /** Construct the sequence. */
  public A380224() {
    super(Measure.ISOLATED_VALUE);
  }
}
