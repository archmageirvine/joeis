package irvine.oeis.a152;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A152230 Triangle read by rows, binomial transform of A122196.
 * @author Gregory Morse
 */
public class A152230 extends BaseTriangle {

  /** Construct the sequence. */
  public A152230() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Integers.SINGLETON.sum(2L * k, n, j -> Binomial.binomial(n, j).multiply(j + 1 - 2L * k));
  }
}
