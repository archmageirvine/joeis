package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380505 Split A377091 into sublists consisting of runs of terms with the same sign. Sequence gives k's such that A377091(k) is the first term of those sublists whose terms form an arithmetic progression with common difference 1 or -1.
 * A377091(k) is the first term of those sublists whose terms form an arithmetic progression with common difference
 * 1 or -1.
 * @author Gregory Morse
 */
public class A380505 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380505() {
    super(Measure.UNIT_INDEX);
  }
}
