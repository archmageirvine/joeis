package irvine.oeis.a378;

import irvine.oeis.gf.EgfSequence;

/**
 * A378280 Number of subgroups of S_n isomorphic to S_4, where S_n is the n-th symmetric group.
 * @author Gregory Morse
 */
public class A378280 extends EgfSequence {

  /** Construct the sequence. */
  public A378280() {
    super(0, "(exp(x+x^2/2+x^3+x^4+7*x^6/6+x^8/2+3*x^12/4+x^24/24)-exp(x+x^2/2+x^3+x^6/6))/24");
  }
}
