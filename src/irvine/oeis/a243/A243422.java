package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243422 Number of Dyck paths of semilength n having exactly 10 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243422 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243422() {
    super(22, "UDUUDU", 10);
  }
}
