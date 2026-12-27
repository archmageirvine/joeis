package irvine.oeis.a130;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A130157 a(1)=1. a(n) = number of earlier terms of {a(k)} that are coprime to A130158(n-1).
 * @author Gregory Morse
 */
public class A130157 extends Sequence1 {

  private final List<Z> mEarlier = new ArrayList<>();
  private final List<Z> mTable = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    Z value = Z.ONE;
    if (mN > 0) {
      final Z divisor = mTable.get(mN - 1);
      value = Z.ZERO;
      for (final Z v : mEarlier) {
        if (v.gcd(divisor).isOne()) {
          value = value.add(1);
        }
      }
    }
    mEarlier.add(value);
    mTable.addAll(Arrays.asList(Jaguar.factor(value).divisorsSorted()));
    ++mN;
    return value;
  }
}
