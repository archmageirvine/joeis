package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403104 Smallest composite squarefree number k with n distinct prime factors whose prime factors have prime arithmetic mean.
 * @author Sean A. Irvine
 */
public class A403104 extends Sequence2 {

  private long mP = 2;
  private Z mProd = Z.ONE;
  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    mP = Functions.NEXT_PRIME.l(mP);
    mProd = mProd.multiply(mP);
    Z k = mProd;
    while (true) {
      if (Functions.OMEGA.i(k) == mN && Predicates.SQUARE_FREE.is(k)) {
        final Z s = Functions.SUM.z(Jaguar.factor(k).toZArray());
        final Z[] qr = s.divideAndRemainder(mN);
        if (qr[1].isZero() && qr[0].isProbablePrime()) {
          return k;
        }
      }
      k = k.add(2);
    }
  }
}

