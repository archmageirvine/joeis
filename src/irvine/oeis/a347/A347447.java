package irvine.oeis.a347;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A347447 Number of strict factorizations of n with alternating product &gt; 1.
 * @author Gregory Morse
 */
public class A347447 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A347447() {
    super(n -> true, true, k -> (k & 1) != 0);
  }
}
