package irvine.oeis.a262;

import irvine.oeis.DivisorSubtractionBranches;

/**
 * A262695 a(n)=0 if n is in A259934, otherwise 1 + number of steps to reach the farthest leaf in that finite branch of the tree defined by edge-relation A049820(child) = parent.
 * @author Gregory Morse
 */
public class A262695 extends DivisorSubtractionBranches {

  /** Construct the sequence. */
  public A262695() {
    super(Statistic.HEIGHT);
  }
}
