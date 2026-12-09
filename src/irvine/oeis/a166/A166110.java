package irvine.oeis.a166;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A166110 A positive integer n is included if the longest contiguous run of similar digits in binary n is of 0's.
 * @author Gregory Morse
 */
public class A166110 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A166110() {
    super(runs -> longest(runs, 0) >= longest(runs, 1));
  }
}
