package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A285620 Number of circulant graphs on n vertices up to Cayley isomorphism.
 * @author Gregory Morse
 */
public class A285620 extends Sequence1 {

  private final boolean mOriented;
  private int mN = 0;

  /**
   * Construct a sequence.
   * @param oriented whether opposite steps are mutually exclusive
   */
  protected A285620(final boolean oriented) {
    mOriented = oriented;
  }

  /** Construct the sequence. */
  public A285620() {
    this(false);
  }

  private int cycles(final int k) {
    final boolean[] seen = new boolean[mN];
    int count = 0;
    for (int i = 1; i <= mN / 2; ++i) {
      if (!seen[i]) {
        int j = i;
        do {
          seen[j] = true;
          seen[mN - j] = true;
          j = (int) ((long) j * k % mN);
        } while (j != i && j != mN - i);
        // An orbit containing its negative must be empty in an oriented graph.
        if (!mOriented || j != mN - i) {
          ++count;
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (Functions.GCD.i(k, mN) == 1) {
        sum = sum.add((mOriented ? Z.THREE : Z.TWO).pow(cycles(k)));
      }
    }
    return sum.divide(Functions.PHI.l(mN));
  }
}
