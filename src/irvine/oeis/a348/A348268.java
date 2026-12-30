package irvine.oeis.a348;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000040;
import irvine.oeis.a102.A102659;

/**
 * A348268 Mapping between Lyndon factorization and prime factorization.
 * @author Gregory Morse
 */
public class A348268 extends Sequence0 {

  private final Sequence mWords = new A102659().skip(1);
  private final Sequence mPrimes = new A000040();
  private final HashMap<String, Z> mMap = new HashMap<>();
  private long mN = -1;

  @Override
  public Z next() {
    final String word = new StringBuilder(Long.toBinaryString(++mN)).reverse().toString();
    Z product = Z.ONE;
    int pos = 0;
    for (final int len : LyndonFactorSequence.binary(mN, false, true, false)) {
      final String factor = word.substring(pos, pos + len);
      while (!mMap.containsKey(factor)) {
        // The table uses shortlex order on the words, not on their reversals.
        mMap.put(mWords.next().toString().replace('1', '0').replace('2', '1'), mPrimes.next());
      }
      product = product.multiply(mMap.get(factor));
      pos += len;
    }
    return product;
  }
}
