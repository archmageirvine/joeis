package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.a001.A001519;

/**
 * A140362 Semiprimes pq that divide the sum of the squares of their divisors, 1+p^2+q^2+(pq)^2.
 * @author Georg Fischer
 */
public class A140362 extends A001519 {

  private Z mPrev = super.next();

  /** Construct the sequence. */
  public A140362() {
    setOffset(1);
  }

  @Override
  public Z next() {
    // By Alekseyev and Noe, both factors are consecutive odd-indexed Fibonacci numbers.
    while (true) {
      final Z p = mPrev;
      mPrev = super.next();
      if (p.isProbablePrime() && mPrev.isProbablePrime()) {
        return p.multiply(mPrev);
      }
    }
  }
}
