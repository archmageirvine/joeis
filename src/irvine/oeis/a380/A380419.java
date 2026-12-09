package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380419 Split A377091 into sublists consisting of runs of terms with the same sign. Then a(n) = 1 if terms in the n-th sublist form an arithmetic progression with common difference 1 or -1, 0 otherwise.
 * n-th sublist form an arithmetic progression with common difference 1 or -1, 0 otherwise.
 * @author Gregory Morse
 */
public class A380419 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380419() {
    super(Measure.UNIT);
  }
}
