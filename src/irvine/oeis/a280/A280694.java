package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A280694 Largest Lucas number (A000032) dividing n.
 * @author Gregory Morse
 */
public class A280694 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN);
    Z best = Z.ONE;
    for (long k = 0; ; ++k) {
      final Z d = Functions.LUCAS.z(k);
      if (d.compareTo(x) > 0) {
        return best;
      }
      if (k != 1 && x.mod(d).isZero()) {
        best = d;
      }
    }
  }
}
