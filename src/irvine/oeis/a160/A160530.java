package irvine.oeis.a160;

import java.util.Arrays;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A160530 Positive integers that contain only odd-length runs of 0's and 1's in their binary expansion.
 * @author Gregory Morse
 */
public class A160530 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A160530() {
    super(runs -> Arrays.stream(runs).allMatch(k -> (k & 1) == 1));
  }
}
