package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032053 "BGJ" (reversible, element, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032053 extends A032052 {

  /** Construct the sequence. */
  public A032053() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
