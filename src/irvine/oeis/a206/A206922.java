package irvine.oeis.a206;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A206922 Root of the n-th binary palindrome. Least number r &gt; 1 such that A006995(n) can be represented by a finite or infinite number of iterations A006995(A006995(A006995(...(...(r))...).
 * @author Gregory Morse
 */
public class A206922 extends Sequence1 {

  private final DirectSequence mIndex = DirectSequence.forceCreate(0, new A206915());
  private long mN = 0;

  @Override
  public Z next() {
    long k = ++mN;
    while (k != 3 && Predicates.PALINDROME.is(2, k)) {
      k = mIndex.a(k).longValueExact();
    }
    return Z.valueOf(k);
  }
}
