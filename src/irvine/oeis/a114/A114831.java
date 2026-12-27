package irvine.oeis.a114;

import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A114831 Each term is previous term plus floor of harmonic mean of two previous terms.
 * @author Gregory Morse
 */
public class A114831 extends AbstractSequence {

  private final BinaryOperator<Z> mMean;
  private Z mA;
  private Z mB;

  protected A114831(final int offset, final BinaryOperator<Z> mean) {
    super(offset);
    mMean = mean;
    mA = Z.valueOf(offset);
    mB = mA.add(1);
  }

  /** Construct the sequence. */
  public A114831() {
    this(1, (a, b) -> a.multiply(b).multiply2().divide(a.add(b)));
  }

  @Override
  public Z next() {
    final Z t = mA;
    mA = mB;
    mB = mB.add(mMean.apply(t, mB));
    return t;
  }
}
