package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032221 Number of ways to partition n labeled elements into pie slices of different sizes of at least 2, allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032221 extends A032209 {

  /** Construct the sequence. */
  public A032221() {
    super(Distinct.SIZES, k -> k == 1 ? Z.ZERO : Z.ONE);
  }
}
