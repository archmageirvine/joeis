package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A243876 Number of Dyck paths of semilength n having exactly 6 (possibly overlapping) occurrences of the consecutive steps UDUUUDDDUD (with U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A243876 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A243876() {
    super(25, "UDUUUDDDUD", 6);
  }
}
