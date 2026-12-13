package irvine.oeis.a384;

import irvine.math.Josephus;
import irvine.oeis.LambdaSequence;
import irvine.util.Permutation;

/**
 * A384753 Order of the permutation of {1,...,n} formed by a Josephus elimination variation: take 2, skip 1.
 * @author Gregory Morse
 */
public class A384753 extends LambdaSequence {

  /** Construct the sequence. */
  public A384753() {
    super(1, n -> Permutation.order(Josephus.permutation(Math.toIntExact(n), k -> k == 1 ? 1 : 1 + k % 2)));
  }
}
