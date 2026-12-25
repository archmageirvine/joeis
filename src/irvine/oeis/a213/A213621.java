package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a144.A144845;

/**
 * A213621 The denominator of the Bernoulli polynomial B(n,x) divided by the Clausen number C(n), A144845(n)/A141056(n).
 * @author Gregory Morse
 */
public class A213621 extends Sequence0 {

  private final A144845 mPolynomial = new A144845();
  private int mN = -1;

  @Override
  public Z next() {
    final Z clausen = (++mN & 1) != 0 ? Z.TWO : Functions.BERNOULLI.q(mN).den();
    return mPolynomial.next().divide(clausen);
  }
}
