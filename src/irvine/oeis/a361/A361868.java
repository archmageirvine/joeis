package irvine.oeis.a361;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A361868 Positive integers &gt; 1 whose prime indices satisfy (maximum) &gt;= 2*(median).
 * @author Gregory Morse
 */
public class A361868 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A361868() {
    super(false, p -> p[0] >= median2(p));
  }
}
