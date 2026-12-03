package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A167145 Column 0 of the matrix 5th power of triangle A167015.
 * @author Gregory Morse
 */
public class A167145 extends TriangleSelector {

  /** Construct the sequence. */
  public A167145() {
    super(0, new UnitMatrixPowerTriangle(new A167015(), 5), 0, n -> new int[] {n, 0});
  }
}
