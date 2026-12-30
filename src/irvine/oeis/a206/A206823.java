package irvine.oeis.a206;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A206823 Triangular array read by rows: T(n,k) is the number of functions f:{1,2,...,n}-&gt;{1,2,...,n} with exactly k elements x such that |f^(-1)(x)| = 1; n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A206823 extends BaseTriangle {

  private final int mShift;

  /**
   * Count functions from n - shift objects to n boxes by number of singleton boxes.
   * @param shift difference between box and object counts
   */
  protected A206823(final int shift) {
    super(shift, shift, 0);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A206823() {
    this(0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int m = n - mShift;
    // Mark j singleton boxes, then invert the binomial transform.
    Z sum = Z.ZERO;
    Z falling = Z.ONE;
    for (int j = 0; j <= m; ++j) {
      if (j >= k) {
        final Z term = Binomial.binomial(n, j).multiply(falling).multiply(Z.valueOf(n - j).pow(m - j)).multiply(Binomial.binomial(j, k));
        sum = ((j - k) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
      falling = falling.multiply(m - j);
    }
    return sum;
  }
}
