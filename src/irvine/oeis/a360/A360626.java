package irvine.oeis.a360;

import irvine.math.z.Z;

/**
 * A360626 Number of multisets of nonempty words over binary alphabet where each letter occurs n times.
 * @author Gregory Morse
 */
public class A360626 extends A360634 {

  private int mN = -1;

  protected A360626(final boolean distinct) {
    super(distinct, Integer.MAX_VALUE);
  }

  /** Construct the sequence. */
  public A360626() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN > 0) {
      nextRow();
    }
    return nextRow()[mN];
  }
}
