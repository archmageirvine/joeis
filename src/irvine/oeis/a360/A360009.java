package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360009 Numbers whose prime indices have integer mean and integer median.
 * @author Gregory Morse
 */
public class A360009 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360009() {
    super(false, p -> sum(p) % p.length == 0 && (median2(p) & 1) == 0);
  }
}
