package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A167142 Column 0 of the matrix square of triangle A167015.
 * @author Gregory Morse
 */
public class A167142 extends TriangleSelector {

  /** Construct the sequence. */
  public A167142() {
    super(0, new UnitMatrixPowerTriangle(new A167015(), 2), 0, n -> new int[] {n, 0});
  }
}
