package irvine.oeis.a380;

import irvine.oeis.SquareDistanceLocalSequence;

/**
 * A380225 Numbers k &gt; 0 such that both |b(k) - b(k-1)| and |b(k+1) - b(k)| are greater than 1, where b is A377091.
 * A377091.
 * @author Gregory Morse
 */
public class A380225 extends SquareDistanceLocalSequence {

  /** Construct the sequence. */
  public A380225() {
    super(Measure.ISOLATED_INDEX);
  }
}
