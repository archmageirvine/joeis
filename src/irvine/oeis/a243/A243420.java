package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243420 Number of Dyck paths of semilength n having exactly 8 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243420 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243420() {
    super(18, "UDUUDU", 8);
  }
}
