package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247311
 * @author Gregory Morse
 */
public class A247311 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247311() {
    super(2, 0, ALL_ENDPOINTS, new int[] {-1, 0, 1});
  }
}
