package irvine.oeis.a166;

import java.util.Arrays;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A166535 Positive integers whose binary representation does not contain a run of more than three consecutive 0's or 1's.
 * @author Gregory Morse
 */
public class A166535 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A166535() {
    super(runs -> Arrays.stream(runs).allMatch(k -> k <= 3));
  }
}
