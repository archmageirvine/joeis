package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243416 Number of Dyck paths of semilength n having exactly 4 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243416 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243416() {
    super(10, "UDUUDU", 4);
  }
}
