package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243874 Number of Dyck paths of semilength n having exactly 4 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243874 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243874() {
    super(17, "UDUUUDDDUD", 4);
  }
}
