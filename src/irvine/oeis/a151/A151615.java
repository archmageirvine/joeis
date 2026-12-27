package irvine.oeis.a151;

import irvine.oeis.a057.A057282;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A151615 Row sums of A057282.
 * @author Gregory Morse
 */
public class A151615 extends RowSumSequence {

  /** Construct the sequence. */
  public A151615() {
    super(1, new A057282());
  }
}
