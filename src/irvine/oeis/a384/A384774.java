package irvine.oeis.a384;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384774 Elimination order of the first person in a variation of the Josephus problem in which first three people are skipped, then one is eliminated, repeating until all n people are eliminated.
 * @author Gregory Morse
 */
public class A384774 extends LambdaSequence {

  /** Construct the sequence. */
  public A384774() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> 4)));
  }
}
