package irvine.oeis.a129;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a030.A030431;

/**
 * A129746 Numbers k such that the sum of the first k primes with the final digit 3 is prime.
 * @author Gregory Morse
 */
public class A129746 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A129746() {
    super(1, 1, new PartialSumSequence(new A030431()), t -> t.isProbablePrime());
  }
}
