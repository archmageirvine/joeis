package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166602 Numbers k such that Sum_{i=1..k} i^2 divides Product_{i=1..k} i^2.
 * @author Gregory Morse
 */
public class A166602 extends Sequence1 {

  private final int mPower;
  private long mN = 0;
  private Z mFactorial = Z.ONE;
  private Z mSum = Z.ZERO;

  protected A166602(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A166602() {
    this(2);
  }

  @Override
  public Z next() {
    do {
      mSum = mSum.add(Z.valueOf(++mN).pow(mPower));
      mFactorial = mFactorial.multiply(mN);
    } while (!mFactorial.mod(mSum).modPow(mPower, mSum).isZero());
    return Z.valueOf(mN);
  }
}
