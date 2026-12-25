package irvine.oeis.a162;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A162363 Binary Keith numbers, excluding positive powers of 2 that are larger than 1.
 * @author Gregory Morse
 */
public class A162363 extends Sequence1 {

  private int mDigits = 1;
  private Iterator<Z> mTerms = Collections.singleton(Z.ONE).iterator();

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final Set<Z> terms = new TreeSet<>();
      ++mDigits;
      // With width remaining bits, the first generated Keith terms are
      // 2^(mDigits - width) times the population count, less the binary prefix.
      for (int width = 1; width <= mDigits; ++width) {
        final Z radix = Z.ONE.shiftLeft(width);
        final Z divisor = radix.add(1);
        for (int ones = 2; ones <= mDigits; ++ones) {
          final Z[] qr = Z.valueOf(ones).shiftLeft(mDigits - width).divideAndRemainder(divisor);
          if (qr[1].compareTo(radix) < 0) {
            final Z candidate = qr[0].shiftLeft(width).add(qr[1]);
            if (candidate.bitLength() == mDigits && candidate.bitCount() == ones) {
              terms.add(candidate);
            }
          }
        }
      }
      mTerms = terms.iterator();
    }
    return mTerms.next();
  }
}
