package irvine.oeis.a066;

import irvine.oeis.FiniteSequence;

/**
 * A066367 The floor(prime(n)/n)-perfect numbers, where prime(n) denotes the n-th prime and f-perfect numbers for an arithmetical function f are defined in A066218.
 * @author Sean A. Irvine
 */
public class A066367 extends FiniteSequence {

  /** Construct the sequence. */
  public A066367() {
    super(1, FINITE, 5, 7, 11, 49, 169);
  }
}
