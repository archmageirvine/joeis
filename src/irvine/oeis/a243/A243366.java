package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A243366 Number T(n,k) of Dyck paths of semilength n having exactly k (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor(n/2)-1), read by rows.
 * @author Gregory Morse
 */
public class A243366 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A243366() {
    super("UDUUDU", 2, 2);
  }
}
