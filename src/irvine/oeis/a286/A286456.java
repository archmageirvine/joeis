package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;
import irvine.oeis.a243.A243503;

/**
 * A286456 Compound filter: a(n) = P(A056239(n), A243503(n)), with a(1) = 0, where P(n,k) is sequence A000027 used as a pairing function.
 * @author Gregory Morse
 */
public class A286456 extends Sequence1 {

  private final A056239 mFirst = new A056239();
  private final A243503 mSecond = new A243503();

  @Override
  public Z next() {
    final Z x = mFirst.next();
    final Z y = mSecond.next();
    return x.isZero() ? Z.ZERO : A286559.pair(x, y);
  }
}
