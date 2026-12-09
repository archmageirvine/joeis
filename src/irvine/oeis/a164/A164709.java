package irvine.oeis.a164;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A164709 A positive integer n is included if all runs of 1's in binary n are of the same length, and if there are at least two runs of 1's.
 * @author Gregory Morse
 */
public class A164709 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A164709() {
    super(runs -> runs.length >= 3 && !nonuniform(runs, 1));
  }
}
