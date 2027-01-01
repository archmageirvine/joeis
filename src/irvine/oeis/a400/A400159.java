package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a249.A249739;
import irvine.oeis.a380.A380528;

/**
 * A400159 a(n) = A249739(n) - A380528(n).
 * @author Gregory Morse
 */
public class A400159 extends Sequence1 {

  private final A249739 mNonunitary = new A249739();
  private final A380528 mPrime = new A380528();

  @Override
  public Z next() {
    return mNonunitary.next().subtract(mPrime.next());
  }
}
