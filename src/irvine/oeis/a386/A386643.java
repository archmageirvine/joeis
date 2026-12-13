package irvine.oeis.a386;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A386643 Elimination order of the first person in a variation of the Josephus problem in which one person is skipped, then one is eliminated, then two people are skipped and one eliminated, then three people are skipped and so on.
 * @author Gregory Morse
 */
public class A386643 extends LambdaSequence {

  /** Construct the sequence. */
  public A386643() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> (long) k + 1)));
  }
}
