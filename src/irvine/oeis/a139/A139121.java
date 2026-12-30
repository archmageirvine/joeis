package irvine.oeis.a139;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a167.A167507;

/**
 * A139121 Total number of letters in the preceding terms spelled out in French.
 * @author Gregory Morse
 */
public class A139121 extends Sequence1 {

  private int mN = 0;

  protected int count(final String word) {
    return word.length();
  }

  @Override
  public Z next() {
    final int n = mN;
    mN = Math.addExact(mN, count(A167507.letters(n)));
    return Z.valueOf(n);
  }
}
