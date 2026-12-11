package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243879 Number of Dyck paths of semilength n having exactly 9 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243879 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243879() {
    super(37, "UDUUUDDDUD", 9);
  }
}
