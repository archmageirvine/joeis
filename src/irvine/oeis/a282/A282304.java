package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A282304 a(n) is the least k &gt; 0 such that A282291(n+k) != A282291(n) * A282291(k+1).
 * @author Gregory Morse
 */
public class A282304 extends AbstractSequence {

  private final DirectSequence mSeq = DirectSequence.create(1, new A282291());
  private long mN = 1;

  /** Construct the sequence. */
  public A282304() {
    super(2);
  }

  @Override
  public Z next() {
    final Z t = mSeq.a(++mN);
    long k = 1;
    while (mSeq.a(mN + k).equals(t.multiply(mSeq.a(k + 1)))) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
