package irvine.oeis.a380;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A380588 Split A377091 into sublists consisting of runs of terms with the same sign. Then a(n) is max(b) - min(b), where b is the n-th sublist.
 * where b is the n-th sublist.
 * @author Gregory Morse
 */
public class A380588 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A380588() {
    super(Measure.SPAN);
  }
}
