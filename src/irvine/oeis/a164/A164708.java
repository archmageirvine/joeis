package irvine.oeis.a164;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A164708 Those positive integers missing from sequence A164707. Those positive integers that, when written in binary, contain at least two runs of 1's that are of differing lengths.
 * @author Gregory Morse
 */
public class A164708 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A164708() {
    super(runs -> nonuniform(runs, 1));
  }
}
