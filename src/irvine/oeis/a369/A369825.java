package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A369825 a(1,2) = 1,2; thereafter let i = a(n-2) and r(n) = a(1)*a(2)*...*a(n-1): a(n) is the smallest novel multiple m of w = rad(r(n))/rad(i), where rad is A007947.
 * @author Gregory Morse
 */
public class A369825 extends LeastUnusedMultipleSequence {

  private Z mRad = Z.ONE;

  /** Construct the sequence. */
  public A369825() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mRad = mRad.lcm(Functions.RAD.z(j));
    return multiple(mRad.divide(mRad.gcd(i)));
  }
}
