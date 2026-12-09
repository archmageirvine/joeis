package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380418 Split A377091 into sublists consisting of runs of terms with the same sign. Then a(n) = 1 if terms (in absolute value) in the n-th sublist form an arithmetic progression with common difference -1, 0 otherwise.
 * absolute value) in the n-th sublist form an arithmetic progression with common difference -1, 0 otherwise.
 * @author Gregory Morse
 */
public class A380418 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380418() {
    super(Measure.ABS_DOWN);
  }
}
