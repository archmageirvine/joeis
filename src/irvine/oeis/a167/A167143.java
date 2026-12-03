package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A167143 Column 0 of the matrix cube of triangle A167015.
 * @author Gregory Morse
 */
public class A167143 extends TriangleSelector {

  /** Construct the sequence. */
  public A167143() {
    super(0, new UnitMatrixPowerTriangle(new A167015(), 3), 0, n -> new int[] {n, 0});
  }
}
