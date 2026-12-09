package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380510 Split A377091 into sublists consisting of runs of terms with the same sign. Then a(n) = 1 if sorted terms in the n-th sublist form an arithmetic progression with common difference 1, 0 otherwise.
 * in the n-th sublist form an arithmetic progression with common difference 1, 0 otherwise.
 * @author Gregory Morse
 */
public class A380510 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380510() {
    super(Measure.SORTED_UNIT);
  }
}
