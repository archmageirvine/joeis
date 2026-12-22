package irvine.oeis.a308;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a151.A151800;

/**
 * A308048 a(n) = n - nextprime(ceiling(n/2) - 1), where nextprime(n) is the smallest prime &gt; n.
 * @author Gregory Morse
 */
public class A308048 extends LambdaSequence {

  /** Construct the sequence. */
  public A308048() {
    this(DirectSequence.create(new A151800()));
  }

  private A308048(final DirectSequence a151800) {
    super(1, n -> Z.valueOf(n).subtract(a151800.a(new Q(n, 2).ceiling().subtract(1))));
  }
}
