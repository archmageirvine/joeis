package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032161 Number of rooted compound windmills with n nodes and leaves of 2 colors where any 2 submills extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032161 extends A032160 {

  @Override
  protected Z initial() {
    return Z.TWO;
  }

  /** Construct the sequence. */
  public A032161() {
    super(1);
  }
}
