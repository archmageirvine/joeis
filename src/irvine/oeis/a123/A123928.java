package irvine.oeis.a123;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a030.A030430;

/**
 * A123928 Numbers k such that the sum of the first k primes with the final digit 1 is prime (the number of consecutive prime numbers in A030430 that should be added to obtain A129077(x)).
 * @author Gregory Morse
 */
public class A123928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A123928() {
    super(1, 1, new PartialSumSequence(new A030430()), t -> t.isProbablePrime());
  }
}
