package irvine.oeis.a182;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a010.A010051;
import irvine.oeis.a249.A249669;

/**
 * A182134 Number of primes p such that prime(n) &lt; p &lt; prime(n)^(1 + 1/n).
 * @author Gregory Morse
 */
public class A182134 extends LambdaSequence {

  /** Construct the sequence. */
  public A182134() {
    this(DirectSequence.create(new A000040()), DirectSequence.create(new A010051()), DirectSequence.create(new A249669()));
  }

  private A182134(final DirectSequence a000040, final DirectSequence a010051, final DirectSequence a249669) {
    super(1, n ->
      Integers.SINGLETON.sum(a000040.a(Z.valueOf(n).add(1)).longValueExact(),
        a249669.a(Z.valueOf(n)).longValueExact(), m -> a010051.a(Z.valueOf(m))));
  }
}
