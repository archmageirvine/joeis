package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a385.A385001;

/**
 * A365665 Expansion of Sum_{0&lt;i&lt;j&lt;k&lt;l&lt;m} q^(i+j+k+l+m)/( (1-q^i)*(1-q^j)*(1-q^k)*(1-q^l)*(1-q^m) )^2.
 * @author Gregory Morse
 */
public class A365665 extends AbstractSequence {

  private final A385001 mTriangle = new A385001();
  private final int mK;
  private int mN;

  /**
   * Construct the sequence.
   * @param k number of designated summands
   */
  protected A365665(final int k) {
    super(k * (k + 1) / 2);
    mK = k;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A365665() {
    this(5);
  }

  @Override
  public Z next() {
    return mTriangle.triangleElement(++mN, mK);
  }
}
