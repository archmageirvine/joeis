package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;

/**
 * A373607 Sum of the odd-indexed digits in the primorial base representation (A049345) of n.
 * @author Gregory Morse
 */
public class A373607 extends LambdaSequence {

  /** Construct the sequence. */
  public A373607() {
    super(0, n -> A373606.sum(n, 1));
  }
}
