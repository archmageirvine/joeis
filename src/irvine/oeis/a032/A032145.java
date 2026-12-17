package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032145 Number of ways to partition n labeled elements into pie slices of different odd sizes.
 * @author Sean A. Irvine
 */
public class A032145 extends A032144 {

  /** Construct the sequence. */
  public A032145() {
    super(Distinct.SIZES, k -> Z.valueOf(k & 1));
  }
}
