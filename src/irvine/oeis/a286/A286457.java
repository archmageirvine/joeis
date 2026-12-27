package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a078.A078898;
import irvine.oeis.a246.A246277;

/**
 * A286457 Compound filter: a(n) = P(A078898(n), A246277(n)), with a(1) = 0, where P(n,k) is sequence A000027 used as a pairing function.
 * @author Gregory Morse
 */
public class A286457 extends Sequence1 {

  private final Sequence mX = new A078898().skip();
  private final Sequence mY = new A246277();

  @Override
  public Z next() {
    final Z x = mX.next();
    final Z y = mY.next();
    final Z t = x.add(y).subtract(2);
    return y.isZero() ? Z.ZERO : t.multiply(t.add(1)).divide2().add(x);
  }
}
