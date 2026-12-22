package irvine.oeis.a294;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A294702 Number of permutations of [n] avoiding {1324, 2143, 3412}.
 * @author Gregory Morse
 */
public class A294702 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A294702() {
    super(0, new long[] {1, -9, 33, -62, 64, -38, 10}, new long[] {1, -10, 41, -89, 110, -77, 28, -4});
  }
}
