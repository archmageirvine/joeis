package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243873 Number of Dyck paths of semilength n having exactly 3 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243873 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243873() {
    super(13, "UDUUUDDDUD", 3);
  }
}
