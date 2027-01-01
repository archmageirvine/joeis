package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328834 Square root of the prime factor form (A276086) of the primorial base expansion, computed for such numbers for which it is a square.
 * @author Gregory Morse
 */
public class A328834 extends Sequence1 {

  private final List<Integer> mDigits = new ArrayList<>();
  private Z mRoot = Z.ONE;

  @Override
  public Z next() {
    // Enumerate even primorial digits; their halves are the exponents of the root.
    final Z res = mRoot;
    for (int i = 0; ; ++i) {
      final int p = Functions.PRIME.i(i + 2);
      if (i == mDigits.size()) {
        mDigits.add(0);
      }
      final int d = mDigits.get(i);
      if (d < p / 2) {
        mDigits.set(i, d + 1);
        mRoot = mRoot.multiply(p);
        return res;
      }
      mDigits.set(i, 0);
      mRoot = mRoot.divide(Z.valueOf(p).pow(d));
    }
  }
}
