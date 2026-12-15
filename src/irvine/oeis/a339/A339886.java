package irvine.oeis.a339;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A339886
 * @author Gregory Morse
 */
public class A339886 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A339886() {
    super(true, p -> p[p.length - 1] == 2 && runs(p).length == p[0] - 1);
  }
}
