package irvine.oeis.a118;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a104.A104546;

/**
 * A118926 Invariant column vector V under matrix product A104546*V = V: a(n) = Sum_{k=0,[n/2]} A104546(n,k)*a(k).
 * @author Gregory Morse
 */
public class A118926 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final A104546 mT = new A104546();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = Z.ZERO;
    for (int k = 0; k <= n / 2; ++k) {
      sum = sum.add(mT.next().multiply(n == 0 ? Z.ONE : mA.get(k)));
    }
    mA.add(sum);
    return sum;
  }
}
