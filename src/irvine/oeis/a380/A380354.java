package irvine.oeis.a380;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A380354 a(n) = phi(2 + phi(3 + phi(5 + ... + phi(prime(n))))), where phi is Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A380354 extends Sequence1 {

  private final Sequence mSeq;
  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mPhi = new ArrayList<>();

  protected A380354(final Sequence seq) {
    mSeq = seq;
    mPhi.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A380354() {
    this(new A000040());
  }

  @Override
  public Z next() {
    mTerms.add(mSeq.next());
    Z res = Z.ZERO;
    for (int k = mTerms.size() - 1; k >= 0; --k) {
      final int n = res.add(mTerms.get(k)).intValueExact();
      while (mPhi.size() <= n) {
        mPhi.add(Functions.PHI.z(mPhi.size()));
      }
      res = mPhi.get(n);
    }
    return res;
  }
}
