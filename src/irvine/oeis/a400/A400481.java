package irvine.oeis.a400;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A400481 Generalized hypericosahedral numbers: k*(145*k^3 - 280*k^2 + 179*k - 38)/6, k = 0, +-1, +-2, +-3, ...
 * @author Gregory Morse
 */
public class A400481 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A400481() {
    super(0, "0,1,106,9,348,9,106,1", "1,-1,-4,4,6,-6,-4,4,1,-1");
  }
}
