package irvine.oeis.a241;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a242.A242027;

/**
 * A241980 Number of endofunctions on [n] where all cycle lengths are equal.
 * @author Gregory Morse
 */
public class A241980 extends Sequence0 {

  private final ArrayList<Z> mPerm = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mPerm.size();
    Z total = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        total = total.add(Functions.FACTORIAL.z(n).divide(Z.valueOf(d).pow(n / d)).divide(Functions.FACTORIAL.z(n / d)));
      }
    }
    mPerm.add(total);
    return A242027.count(n, mPerm::get);
  }
}
