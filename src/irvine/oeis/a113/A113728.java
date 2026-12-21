package irvine.oeis.a113;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a031.A031131;

/**
 * A113728 a(n) is the integer between p(n) and p(n+2) which is divisible by (p(n+2)-p(n)), where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A113728 extends LambdaSequence {

  /** Construct the sequence. */
  public A113728() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A031131()));
  }

  private A113728(final DirectSequence a000040, final DirectSequence a031131) {
    super(1, n ->
      a031131.a(Z.valueOf(n)).multiply(new Q(a000040.a(Z.valueOf(n)), a031131.a(Z.valueOf(n))).ceiling()));
  }
}
