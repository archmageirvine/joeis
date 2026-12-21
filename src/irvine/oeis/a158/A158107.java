package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A158107 G.f.: A(x) = exp( Sum_{n&gt;=1} sigma(n)*L(n)*x^n/n ) where Sum_{n&gt;=1} L(n)*x^n/n = log(1+x*A(x)).
 * @author Gregory Morse
 */
public class A158107 extends Sequence0 {

  private final Sequence mG;

  A158107(final Sequence seq) {
    // The transform recovers 1+xG(x).
    mG = new LogDerivativeTransform(seq).skip();
  }

  /** Construct the sequence. */
  public A158107() {
    this(new A158108());
  }

  @Override
  public Z next() {
    return mG.next();
  }
}
