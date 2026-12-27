package irvine.oeis.a332;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A332829 Number of compositions of n such that the difference between adjacent parts is at least two.
 * @author Gregory Morse
 */
public class A332829 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A332829() {
    super(Rule.AT_LEAST_TWO);
  }
}
