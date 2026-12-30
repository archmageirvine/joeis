package irvine.oeis.a317;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004001;

/**
 * A317921 a(1) = a(2) = 1; for n &gt;= 3, a(n) = 3*a(t(n)) - a(n-t(n)) where t = A004001.
 * @author Gregory Morse
 */
public class A317921 extends Sequence1 {

  private final A004001 mH = new A004001();
  private final ArrayList<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    final int k = mH.a(n);
    final Z t = n <= 2 ? Z.ONE : mA.get(k - 1).multiply(3).subtract(mA.get(n - k - 1));
    mA.add(t);
    return t;
  }
}
