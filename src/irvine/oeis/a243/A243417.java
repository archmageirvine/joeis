package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243417 Number of Dyck paths of semilength n having exactly 5 (possibly overlapping) occurrences of the consecutive steps UDUUDU (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243417 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243417() {
    super(12, "UDUUDU", 5);
  }
}
