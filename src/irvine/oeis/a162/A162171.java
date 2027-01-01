package irvine.oeis.a162;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A162171 Third column of A162170.
 * @author Gregory Morse
 */
public class A162171 extends TriangleSelector {

  /** Construct the sequence. */
  public A162171() {
    super(1, new A162170(), 0, n -> new int[] {n + 1, 2});
  }
}
