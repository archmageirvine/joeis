package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032050 "BGJ" (reversible, element, labeled) transform of 1,0,1,0... (odds).
 * @author Sean A. Irvine
 */
public class A032050 extends A032049 {

  /** Construct the sequence. */
  public A032050() {
    super(k -> Z.valueOf(k & 1));
  }
}
