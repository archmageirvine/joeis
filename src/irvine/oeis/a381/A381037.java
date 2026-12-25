package irvine.oeis.a381;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A381037 Numbers with a digit &gt; 1 in their primorial base expansion that are multiples of the corresponding radix primes of all such digits.
 * @author Gregory Morse
 */
public class A381037 extends Sequence1 {

  private List<Z> mPrefixes = new ArrayList<>(List.of(Z.ZERO));
  private Iterator<Z> mTerms = Collections.emptyIterator();
  private int mDigits;

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final Z place = Functions.PRIMORIAL_COUNT.z(mDigits);
      final int radix = Functions.PRIME.i(++mDigits);
      final List<Z> extended = new ArrayList<>(mPrefixes);
      final List<Z> terms = new ArrayList<>();
      for (int d = 1; d < radix; ++d) {
        final Z increment = place.multiply(d);
        for (final Z prefix : mPrefixes) {
          final Z n = increment.add(prefix);
          if (d == 1 || n.mod(radix) == 0) {
            extended.add(n);
            if (d > 1 || A381036.matches(n)) {
              terms.add(n);
            }
          }
        }
      }
      mPrefixes = extended;
      mTerms = terms.iterator();
    }
    return mTerms.next();
  }
}
