package irvine.oeis.a325;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A325698 Numbers with as many even as odd prime indices, counted with multiplicity.
 * @author Gregory Morse
 */
public class A325698 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A325698() {
    super(true, p -> {
      int balance = 0;
      for (final int i : p) {
        balance += (i & 1) == 0 ? 1 : -1;
      }
      return balance == 0;
    });
  }
}
