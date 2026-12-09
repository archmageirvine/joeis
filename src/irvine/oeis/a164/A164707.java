package irvine.oeis.a164;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A164707 A positive integer n is included if all runs of 1's in binary n are of the same length.
 * @author Gregory Morse
 */
public class A164707 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A164707() {
    super(runs -> !nonuniform(runs, 1));
  }
}
