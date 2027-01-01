package irvine.oeis.a400;

import irvine.oeis.LambdaSequence;

/**
 * A400711 Row n = 1 of the array in A400710.
 * @author Gregory Morse
 */
public class A400711 extends LambdaSequence {

  /** Construct the sequence. */
  public A400711() {
    super(0, n -> A400710.add(1, n));
  }
}
