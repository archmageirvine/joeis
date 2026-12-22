package irvine.oeis.a380;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a051.A051904;

/**
 * A380266 a(n) is the numerator of the mean value of A051904(k) at the range k = 1..n.
 * @author Gregory Morse
 */
public class A380266 extends LambdaSequence {

  /** Construct the sequence. */
  public A380266() {
    this(DirectSequence.create(new A051904()));
  }

  private A380266(final DirectSequence a051904) {
    super(1, n -> new Q(Integers.SINGLETON.sum(1, n, k -> a051904.a(Z.valueOf(k))), n).num());
  }
}
