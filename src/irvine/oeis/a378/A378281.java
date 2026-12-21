package irvine.oeis.a378;

import irvine.oeis.gf.EgfSequence;

/**
 * A378281 Number of subgroups of S_n isomorphic to S_5, where S_n is the n-th symmetric group.
 * @author Gregory Morse
 */
public class A378281 extends EgfSequence {

  /** Construct the sequence. */
  public A378281() {
    super(0, "(exp(x+x^2/2+x^5+x^6+3*x^10/2+x^12/2+x^15)-exp(x+x^2/2))/120");
  }
}
