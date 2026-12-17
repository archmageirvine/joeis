package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032038 "BFJ" (reversible, size, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032038 extends A032000 {

  /** Construct the sequence. */
  public A032038() {
    super(Order.REVERSIBLE, Distinct.SIZES, k -> Z.TWO);
  }
}
