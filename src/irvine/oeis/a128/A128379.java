package irvine.oeis.a128;

import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000594;

/**
 * A128379 A000012^23 * A000594.
 * @author Gregory Morse
 */
public class A128379 extends AbstractSequence {

  private final Sequence mSeq;

  protected A128379(final int offset, final int iterations, final UnaryOperator<Sequence> transform) {
    super(offset);
    Sequence seq = new A000594();
    for (int k = 0; k < iterations; ++k) {
      seq = transform.apply(seq);
    }
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A128379() {
    this(1, 23, PartialSumSequence::new);
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
