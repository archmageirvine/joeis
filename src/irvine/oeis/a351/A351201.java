package irvine.oeis.a351;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A351201 Numbers whose multiset of prime factors has a permutation without all distinct runs.
 * @author Gregory Morse
 */
public class A351201 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A351201() {
    super(e -> e.length > 1 && ((e[0] & 1) == 0 || (e[0] >= 3 && (e.length >= 3 || e[1] > 1))));
  }
}
