package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243413 Number of Dyck paths of semilength n having exactly 1 occurrence of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243413 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243413() {
    super(4, "UDUUDU", 1);
  }
}
