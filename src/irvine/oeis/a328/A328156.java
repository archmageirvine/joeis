package irvine.oeis.a328;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A328156 Number of set partitions of [2n] with distinct block sizes and one of the block sizes is n.
 * @author Gregory Morse
 */
public class A328156 extends Sequence0 {

  private final Sequence mRest = new LabelledMultiplicitySequence(1, false, (k, j) -> j == 1);
  private int mN = -1;

  @Override
  public Z next() {
    final Z t = mRest.next();
    // Exclude the single-block partition of the remaining n elements.
    return ++mN == 0 ? Z.ONE : Binomial.binomial(2L * mN, mN).multiply(t.subtract(1));
  }
}
