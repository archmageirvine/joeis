package irvine.oeis.a160;

import java.util.Arrays;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A160532 Those positive integers n that contain runs of 0's and 1's that are each a power of 2 in length when n is represented in binary.
 * @author Gregory Morse
 */
public class A160532 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A160532() {
    super(runs -> Arrays.stream(runs).allMatch(k -> Integer.bitCount(k) == 1));
  }
}
