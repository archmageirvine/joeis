package irvine.oeis.a355;

import irvine.oeis.gf.GfSequence;

/**
 * A355387 Number of ways to choose a distinct subsequence of an integer composition of n.
 * @author Sean A. Irvine
 */
public class A355387 extends GfSequence {

  /** Construct the sequence. */
  public A355387() {
    super(0, "(1-x)/((1-2*x)*(1-A331330(x)))");
  }
}
