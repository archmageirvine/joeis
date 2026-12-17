package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032146 Number of ways to partition n labeled elements into pie slices of different sizes other than one.
 * @author Sean A. Irvine
 */
public class A032146 extends A032144 {

  /** Construct the sequence. */
  public A032146() {
    super(Distinct.SIZES, k -> k == 1 ? Z.ZERO : Z.ONE);
  }
}
