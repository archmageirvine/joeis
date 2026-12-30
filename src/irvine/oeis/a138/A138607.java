package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005408;
import irvine.oeis.a005.A005843;
import irvine.oeis.a008.A008578;

/**
 * A138607 List first A008578(1) odd numbers, then first A008578(2) even numbers, then the next A008578(3) odd numbers, then the next A008578(4) even numbers, etc.
 * @author Gregory Morse
 */
public class A138607 extends Sequence1 {

  private final Sequence mLengths;
  private final Sequence[] mSources;
  private int mIndex = -1;
  private long mRemaining;

  /** Construct the sequence. */
  public A138607() {
    this(new A008578(), new A005408(), new A005843().skip());
  }

  /**
   * Read blocks from the sources in rotation.
   * @param lengths positive block lengths
   * @param sources sequences to interleave
   */
  protected A138607(final Sequence lengths, final Sequence... sources) {
    mLengths = lengths;
    mSources = sources;
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mIndex = (mIndex + 1) % mSources.length;
      mRemaining = mLengths.next().longValueExact();
    }
    --mRemaining;
    return mSources[mIndex].next();
  }
}
