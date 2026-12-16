package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000045;
import irvine.oeis.a094.A094202;

/**
 * A095731 Number of such primes p (A095730) such that Fib(n+1) &lt;= p &lt; Fib(n+2) (where Fib = A000045) and p's Zeckendorf-expansion A014417(p) is palindromic.
 * @author Gregory Morse
 */
public class A095731 extends Sequence1 {

  private final Sequence mFib = new A000045().skip(3);
  private final Sequence mPalindromes = new A094202().skip(2);
  private Z mNext = mPalindromes.next();

  @Override
  public Z next() {
    final Z limit = mFib.next();
    long count = 0;
    while (mNext.compareTo(limit) < 0) {
      if (mNext.isProbablePrime()) {
        ++count;
      }
      mNext = mPalindromes.next();
    }
    return Z.valueOf(count);
  }
}
