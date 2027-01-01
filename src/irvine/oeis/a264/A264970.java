package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a262.A262686;

/**
 * A264970 If A262686(n) = 0, a(n) = 0, otherwise a(n) = 1 + a(A262686(n)), where A262686(n) = largest number k such that k - d(k) = n, or 0 if no such number exists, and d(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A264970 extends Sequence0 {

  private final DirectSequence mParent;
  private long mN = -1;

  protected A264970(final Sequence parent) {
    mParent = DirectSequence.create(0, parent);
  }

  /** Construct the sequence. */
  public A264970() {
    this(new A262686());
  }

  @Override
  public Z next() {
    long k = ++mN;
    long count = 0;
    while ((k = mParent.a(k).longValueExact()) != 0) {
      ++count;
    }
    return Z.valueOf(count);
  }
}
