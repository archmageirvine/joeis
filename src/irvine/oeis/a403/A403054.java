package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001221;
import irvine.oeis.a055.A055631;

/**
 * A403054 Number of numbers k &lt; n not dividing n such that n/gcd(n,k) is prime.
 * @author Gregory Morse
 */
public class A403054 extends LambdaSequence {

  /** Construct the sequence. */
  public A403054() {
    this(DirectSequence.create(new A001221()), DirectSequence.forceCreate(1, new A055631()));
  }

  private A403054(final DirectSequence a001221, final DirectSequence a055631) {
    super(1, n -> a055631.a(Z.valueOf(n)).subtract(a001221.a(Z.valueOf(n))));
  }
}
