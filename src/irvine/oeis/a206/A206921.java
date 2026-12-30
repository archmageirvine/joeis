package irvine.oeis.a206;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A206921 Rank of the n-th binary palindrome. The minimum number of iterations A206915(A206915(...A206915(A006995(n))...)) such that the result is not a binary palindrome, a(3)=1.
 * @author Gregory Morse
 */
public class A206921 extends Sequence1 {

  private final DirectSequence mIndex = DirectSequence.forceCreate(0, new A206915());
  private long mN = 0;

  @Override
  public Z next() {
    long k = ++mN;
    int rank = 1;
    while (k != 3 && Predicates.PALINDROME.is(2, k)) {
      k = mIndex.a(k).longValueExact();
      ++rank;
    }
    return Z.valueOf(rank);
  }
}
