package irvine.oeis.a126;

import irvine.oeis.triangle.RowProductSequence;

/**
 * A126574 a(n) = product of terms in n-th row of triangle A126571.
 * @author Gregory Morse
 */
public class A126574 extends RowProductSequence {

  /** Construct the sequence. */
  public A126574() {
    super(1, new A126571());
  }
}
