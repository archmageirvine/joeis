package irvine.oeis.a339;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007895;

/**
 * A339211 Zeckendorf self numbers: numbers not of the form k + A007895(k).
 * @author Gregory Morse
 */
public class A339211 extends Sequence1 {

  private final Sequence mWeights;
  private final Set<Z> mGenerated = new HashSet<>();
  private Z mN = Z.ZERO;

  /** Construct the sequence. */
  public A339211() {
    this(new A007895());
  }

  /**
   * Construct the sequence of positive numbers not of the form k + w(k).
   * @param weights nonnegative weights w(k) starting at k = 0
   */
  protected A339211(final Sequence weights) {
    mWeights = weights.skip(1);
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
      mGenerated.add(mN.add(mWeights.next()));
    } while (mGenerated.remove(mN));
    return mN;
  }
}
