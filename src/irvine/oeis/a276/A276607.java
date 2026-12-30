package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A276607 Column 1 of A276620: a(n) = A276606(n) - A260723(1+n).
 * @author Gregory Morse
 */
public class A276607 extends Sequence1 {

  private final A276620 mArray = new A276620();
  private long mN = 0;

  @Override
  public Z next() {
    return mArray.a(++mN, 1);
  }
}
