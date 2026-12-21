package irvine.oeis.a294;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A294769 Number of permutations of [n] avoiding {2143, 1423, 1234}.
 * @author Gregory Morse
 */
public class A294769 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A294769() {
    super(0, new long[] {1, -5, 7, -4, 2}, new long[] {1, -6, 11, -9, 4});
  }
}
