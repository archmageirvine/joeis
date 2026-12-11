package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243418 Number of Dyck paths of semilength n having exactly 6 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243418 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243418() {
    super(14, "UDUUDU", 6);
  }
}
