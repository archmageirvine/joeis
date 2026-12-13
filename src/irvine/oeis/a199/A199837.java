package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199837 Number of -n..n arrays x(0..7) of 8 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199837 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A199837() {
    super(8, false);
  }
}
