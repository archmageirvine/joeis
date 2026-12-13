package irvine.oeis.a198;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A198788
 * @author Gregory Morse
 */
public class A198788 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A198788() {
    super(1);
  }

  @Override
  public Z matrixElement(final int k, final int n) {
    return Z.valueOf(Josephus.eliminated(n, n, j -> k));
  }
}
