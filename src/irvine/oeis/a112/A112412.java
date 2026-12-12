package irvine.oeis.a112;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A112412 Number of Dyck paths of semilength n for which the number of ascents of length 1 is equal to the number of descents of length 1.
 * @author Gregory Morse
 */
public class A112412 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A112412() {
    super(Mode.DYCK, Statistic.UNIT_DIFFERENCE, n -> 0);
  }
}
