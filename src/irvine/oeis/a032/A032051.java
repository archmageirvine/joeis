package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032051 "BGJ" (reversible, element, labeled) transform of 0,1,1,1...
 * @author Sean A. Irvine
 */
public class A032051 extends A032049 {

  /** Construct the sequence. */
  public A032051() {
    super(k -> k == 1 ? Z.ZERO : Z.ONE);
  }
}
