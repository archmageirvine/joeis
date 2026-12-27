package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007504;

/**
 * A343812 a(n) = Sum_{i&lt;=n} (A007504(n) mod prime(i)).
 * @author Gregory Morse
 */
public class A343812 extends Sequence1 {

  private final A007504 mSums = new A007504();
  private int mN = 0;

  /** Construct the sequence. */
  public A343812() {
    mSums.next();
  }

  @Override
  public Z next() {
    final Z sum = mSums.next();
    return Integers.SINGLETON.sum(1, ++mN, k -> sum.mod(Functions.PRIME.z(k)));
  }
}
