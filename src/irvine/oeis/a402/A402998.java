package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001615;

/**
 * A402998 Sum of the numbers k &lt; n not dividing n such that n/gcd(n,k) is squarefree.
 * @author Gregory Morse
 */
public class A402998 extends LambdaSequence {

  /** Construct the sequence. */
  public A402998() {
    this(DirectSequence.create(new A001615()), DirectSequence.create(new A402997()));
  }

  private A402998(final DirectSequence a001615, final DirectSequence a402997) {
    super(1, n -> a402997.a(Z.valueOf(n)).subtract(a001615.a(Z.valueOf(n))));
  }
}
