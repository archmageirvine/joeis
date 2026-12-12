package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243421 Number of Dyck paths of semilength n having exactly 9 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243421 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243421() {
    super(20, "UDUUDU", 9);
  }
}
