package irvine.oeis.a400;

import irvine.oeis.LambdaSequence;

/**
 * A400712 Row n = 2 of the array in A400710.
 * @author Gregory Morse
 */
public class A400712 extends LambdaSequence {

  /** Construct the sequence. */
  public A400712() {
    super(0, n -> A400710.add(2, n));
  }
}
