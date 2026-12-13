package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199834 Number of -n..n arrays x(0..4) of 5 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199834 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A199834() {
    super(5, false);
  }
}
