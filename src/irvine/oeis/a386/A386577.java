package irvine.oeis.a386;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A386577 Irregular triangle read by rows where T(n,k) is the number of permutations of the multiset of prime factors of n with k adjacent equal terms.
 * @author Gregory Morse
 */
public class A386577 extends HeinzWords {

  /** Construct the sequence. */
  public A386577() {
    super(1, p -> pairs(CompositionParts.runLengths(p), true));
  }
}
