package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381048
 * @author Gregory Morse
 */
public class A381048 extends LambdaSequence {

  /** Construct the sequence. */
  public A381048() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> 2 - (k + 1) % 2)));
  }
}
