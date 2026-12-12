package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A243838 Number T(n,k) of Dyck paths of semilength n having exactly k (possibly overlapping) occurrences of the consecutive steps UDUUDDUUUUDUDDDDUDUD (with U=(1,1), D=(1,-1)); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-1)/9)), read by rows.
 * @author Gregory Morse
 */
public class A243838 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A243838() {
    super("UDUUDDUUUUDUDDDDUDUD", 1, 9);
  }
}
