package irvine.oeis.a175;

import java.util.Arrays;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A175415 Those positive integers n that when written in binary, each run of 0's and 1's has a length which divides the number of binary digits of n.
 * @author Gregory Morse
 */
public class A175415 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A175415() {
    super(A175415::dividesLength);
  }

  private static boolean dividesLength(final int[] runs) {
    final int length = Arrays.stream(runs).sum();
    return Arrays.stream(runs).allMatch(k -> length % k == 0);
  }
}
