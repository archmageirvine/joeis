package irvine.oeis.a115;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A115079 Matrix log of triangle A051731, where nonzero elements in the matrix log are all unit fractions and represented here by the denominators, with zero elements remaining zero.
 * @author Gregory Morse
 */
public class A115079 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A115079() {
    super(1, 1, 1, (n, k) -> {
      if (n % k != 0) {
        return Z.ZERO;
      }
      final FactorSequence fs = Jaguar.factor(n / k);
      return fs.omega() == 1 ? Z.valueOf(fs.maxExponent()) : Z.ZERO;
    });
  }
}
