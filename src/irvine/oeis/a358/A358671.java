package irvine.oeis.a358;

import irvine.oeis.FilterPositionSequence;

/**
 * A358671 Numbers k such that for all factorizations of k as x*y, the sum x+y is carryfree when the addition is done in the primorial base, A049345.
 * @author Gregory Morse
 */
public class A358671 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358671() {
    super(1, 1, new A358670(), 1);
  }
}
