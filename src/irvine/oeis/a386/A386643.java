package irvine.oeis.a386;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A386643
 * @author Gregory Morse
 */
public class A386643 extends LambdaSequence {

  /** Construct the sequence. */
  public A386643() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> (long) k + 1)));
  }
}
