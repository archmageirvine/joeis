package irvine.oeis.a225;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a157.A157677;

/**
 * A225303 Primes of the form p + (product of digits of p), where p is a prime.
 * @author Gregory Morse
 */
public class A225303 extends A157677 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mP = Z.ZERO;

  @Override
  public Z next() {
    // All unseen images exceed the last prime processed.
    while (mPending.isEmpty() || mPending.first().compareTo(mP) > 0) {
      mP = super.next();
      mPending.add(mP.add(Functions.DIGIT_PRODUCT.z(mP)));
    }
    return mPending.pollFirst();
  }
}
