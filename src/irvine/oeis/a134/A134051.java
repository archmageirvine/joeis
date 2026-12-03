package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A134051 Column 0 of matrix square of triangle A134049; a(n) = [A134049^2](n,0) = A134049(n+1,1)/2^n.
 * @author Gregory Morse
 */
public class A134051 extends TriangleSelector {

  /** Construct the sequence. */
  public A134051() {
    super(0, new UnitMatrixPowerTriangle(new A134049(), 2), 0, n -> new int[] {n, 0});
  }
}
