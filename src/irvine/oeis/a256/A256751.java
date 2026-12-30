package irvine.oeis.a256;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a166.A166133;

/**
 * A256751 Index of A166133(n) in the list of divisors of A166133(n-1)^2 - 1.
 * @author Gregory Morse
 */
public class A256751 extends AbstractSequence {

  private final A166133 mSeq = new A166133();
  private Z mLast;

  /** Construct the sequence. */
  public A256751() {
    super(4);
  }

  @Override
  public Z next() {
    if (mLast == null) {
      mLast = mSeq.skip(2).next();
    }
    final Z[] d = Jaguar.factor(mLast.square().subtract(1)).divisorsSorted();
    mLast = mSeq.next();
    return Z.valueOf(Arrays.binarySearch(d, mLast) + 1);
  }
}
