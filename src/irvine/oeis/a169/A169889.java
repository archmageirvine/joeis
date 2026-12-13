package irvine.oeis.a169;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a059.A059729;

/**
 * A169889 Numbers that are carryless squares in base 10.
 * @author Gregory Morse
 */
public class A169889 extends Sequence1 {

  private final A059729 mSquares = new A059729();
  private Iterator<Z> mValues = Collections.emptyIterator();
  private long mRoot = 0;
  private long mLimit = 10;

  @Override
  public Z next() {
    if (!mValues.hasNext()) {
      // A nonzero leading digit has nonzero square mod 10, so each
      // block of root lengths contributes a single new output length.
      final TreeSet<Z> block = new TreeSet<>();
      while (mRoot < mLimit) {
        block.add(mSquares.next());
        ++mRoot;
      }
      mLimit = Math.multiplyExact(mLimit, 10);
      mValues = block.iterator();
    }
    return mValues.next();
  }
}
