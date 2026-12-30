package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A167504 Number of primes of the form 2^(n-m) 3^m - 1, 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A167504 extends Sequence1 {

  private final int mSign;
  private int mN = 0;

  /** Construct the sequence. */
  public A167504() {
    this(-1);
  }

  protected A167504(final int sign) {
    mSign = sign;
  }

  @Override
  public Z next() {
    int count = 0;
    for (Z t = Z.ONE.shiftLeft(++mN); ; t = t.divide2().multiply(3)) {
      if (t.add(mSign).isProbablePrime()) {
        ++count;
      }
      if (t.isOdd()) {
        return Z.valueOf(count);
      }
    }
  }
}
