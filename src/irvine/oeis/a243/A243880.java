package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243880 Number of Dyck paths of semilength n having exactly 10 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243880 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243880() {
    super(41, "UDUUUDDDUD", 10);
  }
}
