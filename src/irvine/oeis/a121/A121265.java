package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A121265 Descending dungeons: a(10)=10; for n&gt;10, a(n) = a(n-1) read as if it were written in base n.
 * @author Gregory Morse
 */
public class A121265 extends AbstractSequence {

  private long mN = 9;
  private Z mA = Z.TEN;

  /** Construct the sequence. */
  public A121265() {
    super(10);
  }

  @Override
  public Z next() {
    ++mN;
    final String s = mA.toString();
    mA = Z.ZERO;
    for (int k = 0; k < s.length(); ++k) {
      mA = mA.multiply(mN).add(s.charAt(k) - '0');
    }
    return mA;
  }
}
