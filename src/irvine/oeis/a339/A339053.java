package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A339053 a(n) = least k such that the first n-block in A339051 occurs in A339052 beginning at the k-th term.
 * @author Gregory Morse
 */
public class A339053 extends Sequence1 {

  private final DirectSequence mPrefix;
  private final DirectSequence mText;
  private long mStart = 0;
  private long mMatched = 0;
  private long mN = 0;

  protected A339053(final Sequence prefix, final Sequence text) {
    mPrefix = DirectSequence.create(prefix);
    mText = DirectSequence.create(text);
  }

  /** Construct the sequence. */
  public A339053() {
    this(new A339051(), new A339052());
  }

  @Override
  public Z next() {
    ++mN;
    // A longer prefix cannot occur earlier than its predecessor.
    while (mMatched < mN) {
      if (mPrefix.a(mMatched).equals(mText.a(mStart + mMatched))) {
        ++mMatched;
      } else {
        ++mStart;
        mMatched = 0;
      }
    }
    return Z.valueOf(mStart + 1);
  }
}
