package irvine.oeis.a262;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a235.A235266;

/**
 * A262727 Strong (2,3,5)-primes (see comments).
 * @author Gregory Morse
 */
public class A262727 extends Sequence1 {

  private final Predicate<Z> mTest;
  private A235266 mPrimes;

  /** Construct the sequence. */
  public A262727() {
    this(p -> new Z(p.toString(3), 5).isProbablePrime());
  }

  /**
   * Construct the sequence.
   * @param test additional condition on (2,3,5)-primes
   */
  protected A262727(final Predicate<Z> test) {
    mTest = test;
  }

  @Override
  public Z next() {
    if (mPrimes == null) {
      mPrimes = new A235266();
    }
    while (true) {
      final Z p = mPrimes.next();
      if (new Z(p.toString(2), 5).isProbablePrime() && mTest.test(p)) {
        return p;
      }
    }
  }
}
