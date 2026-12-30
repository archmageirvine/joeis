package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A153067 Numerators of the convergents of the continued fraction for L(2, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A153067 extends AbstractSequence {

  private final A153066 mCf = new A153066();
  private Z mA;
  private Z mB;
  private boolean mFirst = true;

  /** Construct the sequence. */
  public A153067() {
    this(Z.ZERO, Z.ONE);
  }

  /**
   * Construct the sequence.
   * @param a initial value at -2
   * @param b initial value at -1
   */
  protected A153067(final Z a, final Z b) {
    super(-2);
    mA = a;
    mB = b;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return mA;
    }
    final Z t = mB;
    mB = mB.multiply(mCf.next()).add(mA);
    mA = t;
    return t;
  }
}
