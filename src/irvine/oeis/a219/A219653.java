package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A219653 Least inverse of A219652; a(n) = minimal i such that A219652(i) = n.
 * @author Gregory Morse
 */
public class A219653 extends Sequence0 {

  private final A219651 mParent = new A219651();
  private long mN;
  private long mFirst = -1;

  @Override
  public Z next() {
    // The parent map is nondecreasing. To gain a level, reach the
    // first vertex whose parent belongs to the preceding level.
    if (mFirst < 0) {
      mFirst = 0;
      mParent.next();
    } else {
      do {
        ++mN;
      } while (mParent.next().compareTo(mFirst) < 0);
      mFirst = mN;
    }
    return Z.valueOf(mFirst);
  }
}
