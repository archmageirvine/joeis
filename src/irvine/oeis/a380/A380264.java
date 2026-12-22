package irvine.oeis.a380;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a051.A051903;

/**
 * A380264 a(n) is the numerator of the mean value of A051903(k) at the range k = 1..n.
 * @author Gregory Morse
 */
public class A380264 extends LambdaSequence {

  /** Construct the sequence. */
  public A380264() {
    this(DirectSequence.create(new A051903()));
  }

  private A380264(final DirectSequence a051903) {
    super(1, n -> new Q(Integers.SINGLETON.sum(1, n, k -> a051903.a(Z.valueOf(k))), n).num());
  }
}
