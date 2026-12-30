package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a226.A226062;

/**
 * A227452 Irregular table where each row lists the partitions occurring on the main trunk of the Bulgarian Solitaire game tree (from the top to the root) for deck of n(n+1)/2 cards. Nonordered partitions are encoded in the runlengths of binary expansion of each term, in the manner explained in A129594.
 * @author Gregory Morse
 */
public class A227452 extends Sequence0 {

  private final A227451 mTop = new A227451();
  private Z mCode = Z.ZERO;

  @Override
  public Z next() {
    final Z next = A226062.step(mCode);
    mCode = next.equals(mCode) ? mTop.next() : next;
    return mCode;
  }
}
