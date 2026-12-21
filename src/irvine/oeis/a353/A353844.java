package irvine.oeis.a353;

import irvine.oeis.FilterPositionSequence;

/**
 * A353844 Starting with the multiset of prime indices of n, repeatedly take the multiset of run-sums until you reach a squarefree number. This number is prime (or 1) iff n belongs to the sequence.
 * @author Gregory Morse
 */
public class A353844 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A353844() {
    super(1, 1, new A353842(), k -> k.isOne() || k.isPrime());
  }
}
