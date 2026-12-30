package irvine.oeis.a082;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A082682 Algebraic degree of R(e^(-n * Pi)), where R(q) is the Rogers-Ramanujan continued fraction.
 * @author Gregory Morse
 */
public class A082682 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    // For tau = n*i/2 the order in Q(i) has conductor f. Since R is
    // a rational q-expansion Hauptmodul of level 5, Shimura reciprocity
    // gives h(-4f^2) times the number of units mod 5 divided by the
    // number of units of the order. The local factor at 5 cancels.
    final Z f = mN.isEven() ? mN.divide2() : mN.multiply2();
    Z degree = f.multiply(4);
    for (final Z p : Jaguar.factor(f).toZArray()) {
      if (!p.isEven() && !Z.FIVE.equals(p)) {
        degree = degree.divide(p).multiply(p.testBit(1) ? p.add(1) : p.subtract(1));
      }
    }
    return degree;
  }
}
