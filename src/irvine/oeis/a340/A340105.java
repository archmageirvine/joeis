package irvine.oeis.a340;

import irvine.oeis.FilterSequence;

/**
 * A340105 Odd products of distinct primes of nonprime index (A007821).
 * @author Gregory Morse
 */
public class A340105 extends FilterSequence {

  /** Construct the sequence. */
  public A340105() {
    super(1, new A340104(), k -> k.isOdd());
  }
}
