package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243878 Number of Dyck paths of semilength n having exactly 8 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243878 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243878() {
    super(33, "UDUUUDDDUD", 8);
  }
}
