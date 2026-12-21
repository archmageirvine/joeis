package irvine.oeis.a141;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A141741 Starting from the 1 in the first line of triangle A141727 choose one of the three digits below it. Repeat down to the other rows. Sequence gives the numbers in base 10 expressed by the collected digits that cannot be reached following any possible path.
 * @author Gregory Morse
 */
public class A141741 extends Sequence0 {

  private final Sequence mSource;
  private final List<Z> mRows = new ArrayList<>();
  private Z mN = Z.ONE;

  protected A141741(final Sequence source) {
    mSource = source;
  }

  /** Construct the sequence. */
  public A141741() {
    this(new A141733());
  }

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final int len = mN.bitLength();
      while (mRows.size() < len) {
        mRows.add(mSource.next());
      }
      Z reachable = Z.ONE;
      for (int k = 1; k < len; ++k) {
        // Each reachable position has three children in the next row.
        final Z children = reachable.or(reachable.shiftLeft(1)).or(reachable.shiftLeft(2));
        final Z row = mRows.get(k);
        reachable = mN.testBit(len - 1 - k) ? children.and(row) : children.andNot(row);
        if (reachable.isZero()) {
          return mN;
        }
      }
    }
  }
}
