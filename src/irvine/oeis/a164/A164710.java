package irvine.oeis.a164;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A164710 A positive integer n is included if all runs of 0's in binary n are of the same length.
 * @author Gregory Morse
 */
public class A164710 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A164710() {
    super(runs -> !nonuniform(runs, 0));
  }
}
