package irvine.oeis.a010;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A010097 Prefix (or Levenshtein) codes for natural numbers.
 * @author Sean A. Irvine
 */
public class A010097 extends CachedSequence {

  /** Construct the sequence. */
  public A010097() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    final String s = Integer.toBinaryString(n);
    return new Z('1' + a(s.length() - 1).toString(2) + s.substring(1), 2);
  }
}
