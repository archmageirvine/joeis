package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A284273 Main diagonal of A284270.
 * @author Gregory Morse
 */
public class A284273 extends Sequence1 {

  private final A284270 mArray = new A284270();
  private long mN = 0;

  @Override
  public Z next() {
    return mArray.a(++mN, mN);
  }
}
