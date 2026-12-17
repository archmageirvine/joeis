package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032219 Number of ways to partition n labeled elements into pie slices of different sizes allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032219 extends A032209 {

  /** Construct the sequence. */
  public A032219() {
    super(Distinct.SIZES, k -> Z.ONE);
  }
}
