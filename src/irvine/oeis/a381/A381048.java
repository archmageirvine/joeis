package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381048 Elimination order of the first person in a variation of the Josephus problem, where there are n people total. During each round the first person is skipped, and the second and the third person are eliminated. Then the process repeats.
 * @author Gregory Morse
 */
public class A381048 extends LambdaSequence {

  /** Construct the sequence. */
  public A381048() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> 2 - (k + 1) % 2)));
  }
}
