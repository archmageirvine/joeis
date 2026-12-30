package irvine.oeis.a276;

import irvine.oeis.a255.A255483;
import irvine.oeis.triangle.Transpose;

/**
 * A276578 Transpose of square array A255483.
 * @author Gregory Morse
 */
public class A276578 extends Transpose {

  /** Construct the sequence. */
  public A276578() {
    super(0, new A255483());
  }
}
