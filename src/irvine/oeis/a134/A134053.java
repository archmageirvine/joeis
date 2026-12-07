package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A134053 Column 0 of matrix 8th power of triangle A134049; a(n) = [A134049^8](n,0) = A134049(n+3,3)/8^n.
 * @author Gregory Morse
 */
public class A134053 extends TriangleSelector {

  /** Construct the sequence. */
  public A134053() {
    super(0, new UnitMatrixPowerTriangle(new A134049(), 8), 0, n -> new int[] {n, 0});
  }
}
