package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A387412 The length of the maximal common prefix of the binary expansions of n and A003961(n), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A387412 extends Sequence1 {

  private final A387413 mSuffix = new A387413();
  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(Long.SIZE - Long.numberOfLeadingZeros(++mN)).subtract(mSuffix.next());
  }
}
