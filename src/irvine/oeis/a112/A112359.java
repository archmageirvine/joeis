package irvine.oeis.a112;

import irvine.oeis.triangle.RowProductSequence;

/**
 * A112359 Product of n-th row of A112358.
 * @author Gregory Morse
 */
public class A112359 extends RowProductSequence {

  /** Construct the sequence. */
  public A112359() {
    super(0, new A112358());
  }
}
