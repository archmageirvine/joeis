package irvine.oeis.a292;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A292683 Numbers divisible by themselves with first digit removed (A217657), excluding multiples of 10.
 * @author Gregory Morse
 */
public class A292683 extends Sequence1 {

  private Z mPower = Z.ONE;
  private int mDigits = 0;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      mPower = mPower.multiply(10);
      ++mDigits;
      final List<Z> terms = new ArrayList<>();
      for (int d = 1; d <= 9; ++d) {
        final Z leading = mPower.multiply(d);
        final FactorSequence fs = new FactorSequence(Jaguar.factor(d));
        fs.add(Z.TWO, FactorSequence.PRIME, mDigits);
        fs.add(Z.FIVE, FactorSequence.PRIME, mDigits);
        for (final Z s : fs.divisorsSorted()) {
          if (s.compareTo(mPower) >= 0) {
            break;
          }
          if (s.mod(10) != 0) {
            terms.add(leading.add(s));
          }
        }
      }
      mTerms = terms.iterator();
    }
    return mTerms.next();
  }

  static List<Z> multipliers(final Z n) {
    final String s = n.toString();
    final int d = s.charAt(0) - '0';
    final Z ratio = n.divide(new Z(s.substring(1))).subtract(1);
    final List<Z> multiples = new ArrayList<>();
    // At four or more extra places, every integral multiplier is divisible by 10.
    for (int power = 1; power <= 1000; power *= 10) {
      for (int e = 1; e <= 9 && ratio.compareTo(Z.valueOf(e)) > 0; ++e) {
        final int numerator = e * power;
        if (numerator % d == 0 && numerator / d % 10 != 0) {
          multiples.add(Z.valueOf(numerator / d));
        }
      }
    }
    Collections.sort(multiples);
    return multiples;
  }

  /** Construct the sequence. */
  public A292683() {
    super();
  }
}
