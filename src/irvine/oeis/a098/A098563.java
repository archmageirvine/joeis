package irvine.oeis.a098;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a030.A030078;

/**
 * A098563 Numbers k such that the sum of the cubes of the first k primes is prime.
 * @author Gregory Morse
 */
public class A098563 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A098563() {
    super(1, 1, new PartialSumSequence(new A030078()), t -> t.isProbablePrime());
  }
}
