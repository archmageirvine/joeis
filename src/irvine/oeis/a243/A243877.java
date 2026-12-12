package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243877 Number of Dyck paths of semilength n having exactly 7 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243877 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243877() {
    super(29, "UDUUUDDDUD", 7);
  }
}
