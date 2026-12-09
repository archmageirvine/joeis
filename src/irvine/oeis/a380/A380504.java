package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380504 Split A377091 into sublists consisting of runs of terms with the same sign. Sequence gives k's such that A377091(k) is the first term of those sublists whose terms (in absolute value) form an arithmetic progression with common difference -1.
 * A377091(k) is the first term of those sublists whose terms (in absolute value) form an arithmetic progression
 * with common difference -1.
 * @author Gregory Morse
 */
public class A380504 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380504() {
    super(Measure.ABS_DOWN_INDEX);
  }
}
