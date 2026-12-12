package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A243881 Number T(n,k) of Dyck paths of semilength n having exactly k (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-1)/4)), read by rows.
 * @author Gregory Morse
 */
public class A243881 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A243881() {
    super("UDUUUDDDUD", 1, 4);
  }
}
