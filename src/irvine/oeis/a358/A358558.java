package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000523;
import irvine.oeis.a049.A049690;

/**
 * A358558 a(n) is the number of pairs (k,m) of positive integers with 1 &lt;= k &lt; m &lt;= n such that gcd(k,m) = 2^t, t &gt; 0.
 * @author Gregory Morse
 */
public class A358558 extends LambdaSequence {

  /** Construct the sequence. */
  public A358558() {
    this(DirectSequence.create(new A000523()), DirectSequence.forceCreate(0, new A049690()));
  }

  private A358558(final DirectSequence a000523, final DirectSequence a049690) {
    super(1, n -> a049690.a(new Q(n, 2).floor()).subtract(a000523.a(Z.valueOf(n))));
  }
}
