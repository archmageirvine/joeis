package irvine.oeis.a038;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A038837 Solutions to HAKMEM Problem 45.
 * @author Gregory Morse
 */
public class A038837 extends A038838 {

  // After the transient, the steps are the roots indexed by H = <2>
  // modulo the odd part m. Their sum vanishes iff H contains a whole
  // kernel of reduction modulo m/p for some p^2 dividing m. Indeed,
  // otherwise H meets each fiber modulo rad(m) at most once, and the
  // corresponding roots are independent over the rad(m)-th cyclotomic field.
  private boolean bounded(final Z m) {
    final FactorSequence fs = Jaguar.factor(m);
    final Z order = Functions.ORDER.z(m, Z.TWO);
    for (final Z p : fs.toZArray()) {
      if (fs.getExponent(p) > 1 && !order.equals(Functions.ORDER.z(m.divide(p), Z.TWO))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (!bounded(n.makeOdd()));
    return n;
  }
}
