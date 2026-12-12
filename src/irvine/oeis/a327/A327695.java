package irvine.oeis.a327;

import irvine.math.partition.CoprimeFactorizations;
import irvine.oeis.LambdaSequence;

/**
 * A327695 Number of non-constant factorizations of n whose distinct factors are pairwise coprime.
 * @author Gregory Morse
 */
public class A327695 extends LambdaSequence {

  /** Construct the sequence. */
  public A327695() {
    super(1, n -> CoprimeFactorizations.count(n, true));
  }
}
