package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a173.A173318;

/**
 * A227740 Integers from 0 to A037834(n) followed by integers from 0 to A037834(n+1) and so on.
 * @author Gregory Morse
 */
public class A227740 extends LambdaSequence {

  /** Construct the sequence. */
  public A227740() {
    this(DirectSequence.forceCreate(0, new A173318()), DirectSequence.forceCreate(1, new A227737()));
  }

  private A227740(final DirectSequence a173318, final DirectSequence a227737) {
    super(1, n -> Z.valueOf(n).subtract(a173318.a(a227737.a(Z.valueOf(n)).subtract(1)).add(1)));
  }
}
