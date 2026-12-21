package irvine.oeis.a120;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A120858 Dispersion of the Beatty sequence ([r*n]: n &gt;= 1), where r = 3 +  8^(1/2): square array D(n,m) (n, m &gt;= 1), read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A120858 extends UpperLeftTriangle {

  private static final CR SLOPE = CR.THREE.add(CR.valueOf(8).sqrt());
  private final IrrationalBeattySequence mFirst = new IrrationalBeattySequence(1, SLOPE.divide(SLOPE.subtract(CR.ONE)));
  private final IrrationalBeattySequence mStep = new IrrationalBeattySequence(1, SLOPE);

  @Override
  public Z matrixElement(final int n, final int m) {
    Z x = mFirst.a(n);
    for (int k = 1; k < m; ++k) {
      x = mStep.a(x);
    }
    return x;
  }

  /** Construct the sequence. */
  public A120858() {
    super(1, 1, 1, 1);
  }
}
