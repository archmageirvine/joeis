package irvine.oeis.a374;

import irvine.oeis.triangle.RowProductSequence;

/**
 * A374431 Row product of A374433.
 * @author Gregory Morse
 */
public class A374431 extends RowProductSequence {

  /** Construct the sequence. */
  public A374431() {
    super(0, new A374433(), false);
  }
}
