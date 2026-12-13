package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;

/**
 * A199839 Number of -n..n arrays x(0..9) of 10 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199839 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A199839() {
    super(10, false);
  }
}
