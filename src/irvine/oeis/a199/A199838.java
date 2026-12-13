package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199838 Number of -n..n arrays x(0..8) of 9 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199838 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A199838() {
    super(9, false);
  }
}
