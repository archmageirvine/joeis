package irvine.oeis.a242;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A242450 Number T(n,k) of Dyck paths of semilength n having exactly k (possibly overlapping) occurrences of the consecutive steps UUDDUDUUUUDUDDDDUUDD (with U=(1,1), D=(1,-1)); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-2)/8)), read by rows.
 * @author Gregory Morse
 */
public class A242450 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A242450() {
    super("UUDDUDUUUUDUDDDDUUDD", 2, 8);
  }
}
