package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;

/**
 * Increasing positive integers excluding the images of all previously selected terms.
 * @author Gregory Morse
 */
public class GreedyImageExclusion extends AbstractSequence {

  private final Set<Z> mExcluded = new HashSet<>();
  private final UnaryOperator<Z> mFirst;
  private final UnaryOperator<Z> mSecond;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param first first exclusion map
   * @param second second exclusion map
   */
  protected GreedyImageExclusion(final int offset, final UnaryOperator<Z> first, final UnaryOperator<Z> second) {
    super(offset);
    mFirst = first;
    mSecond = second;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (mExcluded.remove(mN));
    mExcluded.add(mFirst.apply(mN));
    mExcluded.add(mSecond.apply(mN));
    return mN;
  }
}
