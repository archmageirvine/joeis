package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032220 Number of ways to partition n labeled elements into pie slices of different odd sizes, allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032220 extends A032209 {

  /** Construct the sequence. */
  public A032220() {
    super(Distinct.SIZES, k -> Z.valueOf(k & 1));
  }
}
