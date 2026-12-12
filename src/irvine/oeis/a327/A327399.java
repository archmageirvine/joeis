package irvine.oeis.a327;

import irvine.math.partition.CoprimeFactorizations;
import irvine.oeis.LambdaSequence;

/**
 * A327399 Number of factorizations of n that are constant or whose distinct factors are pairwise coprime.
 * @author Gregory Morse
 */
public class A327399 extends LambdaSequence {

  /** Construct the sequence. */
  public A327399() {
    super(1, n -> CoprimeFactorizations.count(n, false));
  }
}
