package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Labeled loopless digraphs with bounded in-degree, by source components.
 * @author Gregory Morse
 */
public class BoundedIndegreeDigraphs extends Sequence1 {

  private final int mBound;
  private final boolean mStrong;
  private final List<Z> mSigned = new ArrayList<>();
  private final List<Z> mConnected = new ArrayList<>();
  private final List<Z> mMarked = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param bound upper bound on in-degree
   * @param strong require strong connectivity rather than a unique source component
   */
  public BoundedIndegreeDigraphs(final int bound, final boolean strong) {
    mBound = bound;
    mStrong = strong;
    mSigned.add(Z.ZERO);
    mConnected.add(Z.ZERO);
    mMarked.add(Z.ZERO);
  }

  @Override
  public Z next() {
    // Inclusion-exclusion over source components, after Tyler Satchel Orden.
    final int n = mSigned.size();
    Z choices = Z.ONE;
    for (int k = 1; k <= Math.min(n - 1, mBound); ++k) {
      choices = choices.add(Binomial.binomial(n - 1, k));
    }
    Z z = choices.pow(n);
    Z connected = Z.ZERO;
    Z marked = Z.ZERO;
    Z reachable = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      final Z choose = Binomial.binomial(n, j);
      final Z extensions = choose.multiply(choices.pow(n - j));
      z = z.subtract(extensions.multiply(mSigned.get(j)));
      // A = -log(1-Z), W = (1-Z)A in exponential generating functions.
      final Z split = mConnected.get(j).multiply(mSigned.get(n - j));
      connected = connected.add(Binomial.binomial(n - 1, j - 1).multiply(split));
      if (!mStrong) {
        marked = marked.subtract(choose.multiply(split));
        reachable = reachable.add(extensions.multiply(mMarked.get(j)));
      }
    }
    mSigned.add(z);
    connected = connected.add(z);
    mConnected.add(connected);
    if (mStrong) {
      return connected;
    }
    marked = marked.add(connected);
    mMarked.add(marked);
    return reachable.add(marked);
  }
}
