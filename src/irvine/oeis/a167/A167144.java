package irvine.oeis.a167;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A167144 Column 0 of the matrix 4th power of triangle A167015.
 * @author Gregory Morse
 */
public class A167144 extends TriangleSelector {

  /** Construct the sequence. */
  public A167144() {
    super(0, new UnitMatrixPowerTriangle(new A167015(), 4), 0, n -> new int[] {n, 0});
  }
}
