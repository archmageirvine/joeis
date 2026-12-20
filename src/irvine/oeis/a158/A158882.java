package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003319;

/**
 * A158882 G.f. A(x) satisfies: [x^n] A(x)^n = [x^n] A(x)^(n-1) for n&gt;1 with A(0)=A'(0)=1.
 * @author Georg Fischer
 */
public class A158882 extends Sequence0 {

  private final A003319 mSource = new A003319();

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mN == 0 ? mSource.next() : (((mN & 1) == 0) ? mSource.next().negate() : mSource.next());
  }
}
