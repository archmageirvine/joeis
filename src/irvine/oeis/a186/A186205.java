package irvine.oeis.a186;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A186205 The first n-digit prime in the decimal expansion of the golden ratio.
 * @author Gregory Morse
 */
public class A186205 extends Sequence1 {

  private final DecimalExpansionSequence mExpansion;
  private final StringBuilder mDigits = new StringBuilder();
  private int mN = 0;

  protected A186205(final CR x) {
    mExpansion = new DecimalExpansionSequence(x);
  }

  /** Construct the sequence. */
  public A186205() {
    this(CR.PHI);
  }

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; ; ++k) {
      while (mDigits.length() < k + mN) {
        mDigits.append(mExpansion.next());
      }
      if (mDigits.charAt(k) != '0') {
        final Z p = new Z(mDigits.substring(k, k + mN));
        if (p.isProbablePrime()) {
          return p;
        }
      }
    }
  }
}
