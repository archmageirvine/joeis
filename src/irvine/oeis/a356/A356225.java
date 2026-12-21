package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A356225 Number of divisors of n whose prime indices do not cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A356225 extends Sequence1 {

  private final A356224 mSeq = new A356224();
  private long mN;

  @Override
  public Z next() {
    return Functions.SIGMA0.z(++mN).subtract(mSeq.next());
  }
}
