package irvine.oeis.a372;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A372851 Squarefree numbers whose prime indices are the binary indices of some prime number.
 * @author Gregory Morse
 */
public class A372851 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A372851() {
    super(false, p -> distinct(p) && A372850.bits(p).isPrime());
  }
}
