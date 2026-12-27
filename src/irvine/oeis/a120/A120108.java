package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120108 Number triangle T(n,k) = lcm(1,..,n+1)/lcm(1,..,k+1).
 * @author Gregory Morse
 */
public class A120108 extends BaseTriangle {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());
  private final int mStep;

  protected A120108(final int step) {
    super(0, 0, 0);
    mStep = step;
  }

  /** Construct the sequence. */
  public A120108() {
    this(1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mLcm.a(mStep * (n + 1L)).divide(mLcm.a(mStep * (k + 1L)));
  }
}
