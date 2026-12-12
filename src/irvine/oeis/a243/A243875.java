package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243875 Number of Dyck paths of semilength n having exactly 5 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243875 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243875() {
    super(21, "UDUUUDDDUD", 5);
  }
}
