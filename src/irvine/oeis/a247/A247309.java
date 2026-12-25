package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247309
 * @author Gregory Morse
 */
public class A247309 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247309() {
    super(2, 0, ALL_ENDPOINTS, new int[] {-1, 0, 1, 2});
  }
}
