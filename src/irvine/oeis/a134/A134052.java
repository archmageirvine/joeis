package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A134052 Column 0 of matrix 4th power of triangle A134049; a(n) = [A134049^4](n,0) = A134049(n+2,2)/4^n.
 * @author Gregory Morse
 */
public class A134052 extends TriangleSelector {

  /** Construct the sequence. */
  public A134052() {
    super(0, new UnitMatrixPowerTriangle(new A134049(), 4), 0, n -> new int[] {n, 0});
  }
}
