package irvine.oeis.a306;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a099.A099816;
import irvine.oeis.a099.A099817;

/**
 * A306389 Partial sums of (k-th digit of decimal expansion of Pi multiplied by (-1)^k).
 * @author Gregory Morse
 */
public class A306389 extends LambdaSequence {

  /** Construct the sequence. */
  public A306389() {
    this(DirectSequence.forceCreate(1, new A099816()), DirectSequence.forceCreate(1, new A099817()));
  }

  private A306389(final DirectSequence a099816, final DirectSequence a099817) {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(n, 2).floor().longValueExact(), k -> a099817.a(Z.valueOf(k)))
        .subtract(Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).add(1), 2).floor().longValueExact(),
        k -> a099816.a(Z.valueOf(k)))));
  }
}
