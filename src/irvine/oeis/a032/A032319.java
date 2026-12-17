package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032319 Shifts left 2 places under "EGJ" (unordered, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032319 extends A032318 {

  @Override
  protected Z initial() {
    return Z.ONE;
  }

  /** Construct the sequence. */
  public A032319() {
    super(2);
  }
}
