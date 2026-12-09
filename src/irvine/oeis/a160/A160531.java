package irvine.oeis.a160;

import java.util.Arrays;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A160531 Positive integers that contain both odd- and even-length runs of 0's and 1's in their binary representation.
 * @author Gregory Morse
 */
public class A160531 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A160531() {
    super(runs -> Arrays.stream(runs).anyMatch(k -> (k & 1) == 0)
      && Arrays.stream(runs).anyMatch(k -> (k & 1) == 1));
  }
}
