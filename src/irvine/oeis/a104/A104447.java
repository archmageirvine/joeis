package irvine.oeis.a104;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A104447 Column 1 of triangular matrix A104446.
 * @author Gregory Morse
 */
public class A104447 extends TriangleSelector {

  /** Construct the sequence. */
  public A104447() {
    super(0, new A104446(), 0, n -> new int[] {n + 1, 1});
  }
}
