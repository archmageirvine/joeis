package irvine.oeis.a123;

import irvine.oeis.a079.A079487;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A123245 Triangle A079487 with reversed rows.
 * @author Gregory Morse
 */
public class A123245 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A123245() {
    super(new A079487());
  }
}
