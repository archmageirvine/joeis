package irvine.oeis.a164;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A164711 Those positive integers missing from sequence A164710. Those positive integers that, when written in binary, contain at least two runs of 0's that are of differing lengths.
 * @author Gregory Morse
 */
public class A164711 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A164711() {
    super(runs -> nonuniform(runs, 0));
  }
}
