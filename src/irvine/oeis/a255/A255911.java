package irvine.oeis.a255;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.base.HighlyCompositeNumbers;

/**
 * A255911 a(n) is the smallest natural number such that A002182(n) = a(n) * A002182(n - i) for some i &gt; 0, where A002182 is the sequence of highly composite numbers.
 * @author Gregory Morse
 */
public class A255911 extends Sequence2 {
  private final HighlyCompositeNumbers mNumbers = new HighlyCompositeNumbers();
  private final List<Z> mEarlier = new ArrayList<>(List.of(mNumbers.next()));

  @Override
  public Z next() {
    final Z n = mNumbers.next();
    int k = mEarlier.size() - 1;
    while (!n.mod(mEarlier.get(k)).isZero()) {
      --k;
    }
    final Z result = n.divide(mEarlier.get(k));
    mEarlier.add(n);
    return result;
  }
}
