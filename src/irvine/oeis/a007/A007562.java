package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A007562 Number of planted trees where non-root, non-leaf nodes an even distance from root are of degree 2.
 * @author Sean A. Irvine
 */
public class A007562 extends EulerTransform {

  /** Construct the sequence. */
  public A007562() {
    super(1);
    mPreTerms = new Z[] {Z.ONE, Z.ONE};
  }

  // The two alternating transforms have the same initial terms, so coincide.
  @Override
  protected Z advance() {
    return mN <= 2 ? Z.ONE : mBs.get(mN - 2);
  }
}
