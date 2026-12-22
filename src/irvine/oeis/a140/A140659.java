package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A140659 a(n) = floor(A140657(n+2)/10).
 * @author Gregory Morse
 */
public class A140659 extends LambdaSequence {

  /** Construct the sequence. */
  public A140659() {
    this(DirectSequence.forceCreate(0, new A140657()));
  }

  private A140659(final DirectSequence a140657) {
    super(0, n -> new Q(a140657.a(Z.valueOf(n).add(2)), 10).floor());
  }
}
