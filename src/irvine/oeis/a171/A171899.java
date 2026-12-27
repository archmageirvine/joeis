package irvine.oeis.a171;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000002;

/**
 * A171899 Backwards van Eck transform of A000002.
 * @author Gregory Morse
 */
public class A171899 extends Sequence1 {

  private final Map<Z, Z> mLast = new HashMap<>();
  private final Sequence mSeq;
  private Z mN = Z.ZERO;

  protected A171899(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A171899() {
    this(new A000002());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z previous = mLast.put(mSeq.next(), mN);
    return previous == null ? Z.ZERO : mN.subtract(previous);
  }
}
