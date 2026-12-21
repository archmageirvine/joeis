package irvine.oeis.a316;

import irvine.math.z.Z;

/**
 * A316853 Areas of all nondegenerate integer triangles, T, expressed as 16*area(T)^2. a(n) is for the triangle with sides A316841(n, 1..3).
 * @author Gregory Morse
 */
public class A316853 extends A316841 {

  /**
   * Construct the sequence.
   * @param primitive require relatively prime sides
   */
  protected A316853(final boolean primitive) {
    super(primitive);
  }

  /** Construct the sequence. */
  public A316853() {
    this(false);
  }

  @Override
  public Z next() {
    advance();
    final long s = mI + mJ + mK;
    return Z.valueOf(s).multiply(s - 2 * mI).multiply(s - 2 * mJ).multiply(s - 2 * mK);
  }
}
