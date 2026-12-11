package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243415 Number of Dyck paths of semilength n having exactly 3 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243415 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243415() {
    super(8, "UDUUDU", 3);
  }
}
