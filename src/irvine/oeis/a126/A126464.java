package irvine.oeis.a126;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A126464 Row sums of triangle A126460.
 * @author Gregory Morse
 */
public class A126464 extends RowSumSequence {

  /** Construct the sequence. */
  public A126464() {
    super(new A126460());
  }
}
