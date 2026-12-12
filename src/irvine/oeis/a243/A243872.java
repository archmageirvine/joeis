package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243872 Number of Dyck paths of semilength n having exactly 2 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243872 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243872() {
    super(9, "UDUUUDDDUD", 2);
  }
}
