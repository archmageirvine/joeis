package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A347755 Least k that does not appear in A347113(m), 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A347755 extends AbstractSequence {

  /** Construct the sequence. */
  public A347755() {
    super(0);
  }

  private final A347113 mA = new A347113();
  private Z mLeast = Z.ONE;
  @Override
  public Z next() {
    final Z least = mLeast;
    mA.next();
    while (mA.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return least;
  }
}
