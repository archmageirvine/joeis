package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A258122 The multiplicative Wiener index of the cycle graph C_n (n&gt;=3).
 * @author Gregory Morse
 */
public class A258122 extends AbstractSequence {

  private int mN = 2;

  /** Construct the sequence. */
  public A258122() {
    super(3);
  }

  @Override
  public Z next() {
    final int k = ++mN / 2;
    return (mN & 1) == 0 ? Z.valueOf(k).pow(k).multiply(Functions.FACTORIAL.z(k - 1).pow(mN))
      : Functions.FACTORIAL.z(k).pow(mN);
  }
}
