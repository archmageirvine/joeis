package irvine.oeis.a161;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;

/**
 * A161423 Primes in A161420.
 * @author Gregory Morse
 */
public class A161423 extends FilterSequence {

  /** Construct the sequence. */
  public A161423() {
    super(1, new A161420(), ExactPrimePredicate::is);
  }
}
