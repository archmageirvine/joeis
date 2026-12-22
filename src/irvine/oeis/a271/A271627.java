package irvine.oeis.a271;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a007.A007953;

/**
 * A271627 Numbers n such that the sum of the digits of the numbers from 1 to n is a prime.
 * @author Gregory Morse
 */
public class A271627 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A271627() {
    super(1, 0, new PartialSumSequence(new A007953()), v -> v.isProbablePrime());
  }
}
