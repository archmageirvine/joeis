package irvine.oeis.a199;

import irvine.oeis.triangle.RowProductSequence;

/**
 * A199695 Row products of the triangle in A199333.
 * @author Gregory Morse
 */
public class A199695 extends RowProductSequence {

  /** Construct the sequence. */
  public A199695() {
    super(0, new A199333());
  }
}
