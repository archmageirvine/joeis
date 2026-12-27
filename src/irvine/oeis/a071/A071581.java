package irvine.oeis.a071;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003656;

/**
 * A071581 A003656(n)-prime(n).
 * @author Gregory Morse
 */
public class A071581 extends A003656 {

  private int mN = 0;

  @Override
  public Z next() {
    return super.next().subtract(Functions.PRIME.z(++mN));
  }
}
