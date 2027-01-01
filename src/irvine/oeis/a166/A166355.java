package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A166355 Diagonal sums of exponential Riordan array [1+x*tan(x/2),x], A166353.
 * @author Gregory Morse
 */
public class A166355 extends Sequence0 {

  private final LambdaTriangle mTriangle;
  private int mN = -1;

  protected A166355(final LambdaTriangle triangle) {
    mTriangle = triangle;
  }

  /** Construct the sequence. */
  public A166355() {
    this(new A166353());
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mTriangle.a(2L * mN - k, k));
    }
    return sum;
  }
}
