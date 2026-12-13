package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199836 Number of -n..n arrays x(0..6) of 7 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199836 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A199836() {
    super(7, false);
  }
}
