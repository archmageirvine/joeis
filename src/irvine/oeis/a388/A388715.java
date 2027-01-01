package irvine.oeis.a388;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A388715 Numbers with superdiagonal prime signature.
 * @author Gregory Morse
 */
public class A388715 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private final int mFirst;
  private final int mMin;
  private final int mStep;
  private Z mLimit = Z.ZERO;
  private int mPosition = 0;

  /**
   * Construct the sequence.
   * @param first least prime index
   * @param min minimum exponent for the first factor
   * @param step increment of the minimum exponent for each subsequent factor
   */
  protected A388715(final int first, final int min, final int step) {
    mFirst = first;
    mMin = min;
    mStep = step;
  }

  /** Construct the sequence. */
  public A388715() {
    this(1, 1, 1);
  }

  private void generate(final Z n, final int first, final int min, final Z limit) {
    if (n.compareTo(mLimit) > 0) {
      mTerms.add(n);
    }
    for (int i = first; ; ++i) {
      final Z p = Functions.PRIME.z(i);
      Z m = n.multiply(p.pow(min));
      if (m.compareTo(limit) > 0) {
        return;
      }
      do {
        generate(m, i + 1, min + mStep, limit);
        m = m.multiply(p);
      } while (m.compareTo(limit) <= 0);
    }
  }

  @Override
  public Z next() {
    while (mPosition == mTerms.size()) {
      mTerms.clear();
      mPosition = 0;
      final Z limit = mLimit.isZero() ? Z.ONE : mLimit.multiply2();
      generate(Z.ONE, mFirst, mMin, limit);
      Collections.sort(mTerms);
      mLimit = limit;
    }
    return mTerms.get(mPosition++);
  }
}
