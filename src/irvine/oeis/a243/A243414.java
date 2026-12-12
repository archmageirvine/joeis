package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243414 Number of Dyck paths of semilength n having exactly 2 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243414 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243414() {
    super(6, "UDUUDU", 2);
  }
}
