package irvine.oeis.a166;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A166111 A positive integer n is included if the longest contiguous run of similar digits in binary n is of 1's.
 * @author Gregory Morse
 */
public class A166111 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A166111() {
    super(runs -> longest(runs, 1) >= longest(runs, 0));
  }
}
