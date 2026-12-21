package irvine.oeis.a374;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A374252 Irregular triangle read by rows where T(n,k) is the number of permutations of the prime factors of n with k runs.
 * @author Gregory Morse
 */
public class A374252 extends HeinzWords {

  /** Construct the sequence. */
  public A374252() {
    super(2, p -> pairs(CompositionParts.runLengths(p), false));
  }
}
