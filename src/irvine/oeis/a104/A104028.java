package irvine.oeis.a104;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A104028 Column 1 of triangle A104027, which is the matrix inverse of the triangle A056241 of even-indexed trinomial coefficients.
 * @author Gregory Morse
 */
public class A104028 extends TriangleSelector {

  /** Construct the sequence. */
  public A104028() {
    super(0, new A104027(), 0, n -> new int[] {n + 1, 1});
  }
}
