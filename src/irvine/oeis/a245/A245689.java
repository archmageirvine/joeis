package irvine.oeis.a245;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a053.A053669;

/**
 * A245689 Smallest divisor of n that is greater than the smallest prime not dividing n (A053669(n)).
 * @author Gregory Morse
 */
public class A245689 extends AbstractSequence {

  private final A053669 mPrime = new A053669();
  private long mN = 2;

  /** Construct the sequence. */
  public A245689() {
    super(3);
  }

  @Override
  public Z next() {
    final Z p = mPrime.a(++mN);
    for (final Z d : Jaguar.factor(mN).divisorsSorted()) {
      if (d.compareTo(p) > 0) {
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
