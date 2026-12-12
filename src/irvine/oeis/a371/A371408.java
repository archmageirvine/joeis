package irvine.oeis.a371;

import irvine.oeis.base.DyckPathPatternSequence;

/**
 * A371408 Number of Dyck paths of semilength n having exactly three (possibly overlapping) occurrences of the consecutive step pattern UDU, where U = (1,1) and D = (1,-1).
 * @author Gregory Morse
 */
public class A371408 extends DyckPathPatternSequence {

  /** Construct the sequence. */
  public A371408() {
    super(0, "UDU", 3);
  }
}
