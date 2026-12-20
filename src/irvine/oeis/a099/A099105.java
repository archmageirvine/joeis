package irvine.oeis.a099;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a047.A047994;

/**
 * A099105 If n = Product p_i^r_i let Uphi(n) = Product(p_i^r_i - 1). Call (x,y) a square unitary phi amicable pair if Uphi(x)^2 = Uphi(y)^2 = x^2-y^2. Sequence gives x values for square unitary phi amicable pairs.
 * @author Georg Fischer
 */
public class A099105 extends A047994 {

  protected Z select(final Z x, final Z y) {
    return x;
  }

  @Override
  public Z next() {
    while (true) {
      final Z phi = super.next();
      final Z x = Z.valueOf(mN);
      final Z t = x.square().subtract(phi.square());
      if (t.signum() > 0 && t.isSquare()) {
        final Z y = t.sqrt();
        if (y.compareTo(x) < 0 && Jaguar.factor(y).unitaryPhi().equals(phi)) {
          return select(x, y);
        }
      }
    }
  }
}
