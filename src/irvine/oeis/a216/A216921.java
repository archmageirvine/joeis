package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006530;

/**
 * A216921 a(n) = 2*n+1 - gpf(denominator(B\u00b0(2*n))) where B\u00b0(n) are Zagier's modification of the Bernoulli numbers and gpf(n) is the greatest prime factor of n.
 * @author Gregory Morse
 */
public class A216921 extends LambdaSequence {

  /** Construct the sequence. */
  public A216921() {
    this(DirectSequence.create(new A006530()), DirectSequence.forceCreate(1, new A216923()));
  }

  private A216921(final DirectSequence a006530, final DirectSequence a216923) {
    super(1, n -> Z.TWO.multiply(n).add(1).subtract(a006530.a(a216923.a(Z.TWO.multiply(n)))));
  }
}
