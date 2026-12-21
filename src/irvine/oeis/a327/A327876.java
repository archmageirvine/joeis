package irvine.oeis.a327;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A327876 Number of set partitions of [n] with distinct block sizes and one of the block sizes is 1.
 * @author Gregory Morse
 */
public class A327876 extends Sequence0 {

  private final int mSize;
  private final Sequence mRest;
  private int mN = -1;

  protected A327876(final int size) {
    mSize = size;
    mRest = new LabelledMultiplicitySequence(1, false, (k, j) -> k != size && j == 1);
  }

  /** Construct the sequence. */
  public A327876() {
    this(1);
  }

  @Override
  public Z next() {
    return ++mN < mSize ? Z.ZERO : Binomial.binomial(mN, mSize).multiply(mRest.next());
  }
}
