package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243419 Number of Dyck paths of semilength n having exactly 7 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243419 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243419() {
    super(16, "UDUUDU", 7);
  }
}
