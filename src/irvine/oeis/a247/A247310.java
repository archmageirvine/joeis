package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247310
 * @author Gregory Morse
 */
public class A247310 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247310() {
    super(2, 0, ALL_ENDPOINTS, new int[] {1, 2}, new int[] {-1, -2});
  }
}
