package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.RectangularGridReflection;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A225910 Square array read by antidiagonals: a(m,n) is the number of binary pattern classes in the (m,n)-rectangular grid, two patterns are in the same class if one of them can be obtained by a reflection or 180-degree rotation of the other.
 * @author Gregory Morse
 */
public class A225910 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A225910() {
    super(0, 0, 0, -1);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return RectangularGridReflection.colorings(n, k, 2);
  }
}
