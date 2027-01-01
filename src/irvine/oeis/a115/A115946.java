package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A115946 Primes p(k) such that p(k+1)=p(k)+6, p(k+2)=p(k+1)+6, p(k+3)=p(k+2)+6, p(k+4)=p(k+3)+12, p(k+5)=p(k+4)+12.
 * @author Gregory Morse
 */
public class A115946 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A115946() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z s = mTerms[(mCix + 3) & mMask];
    final Z t = mTerms[(mCix + 4) & mMask];
    final Z u = mTerms[(mCix + 5) & mMask];
    return p.add(6).equals(q) && p.add(12).equals(r) && p.add(18).equals(s) && p.add(30).equals(t) && p.add(42).equals(u);
  }
}
