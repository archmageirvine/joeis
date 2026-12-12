package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381591
 * @author Gregory Morse
 */
public class A381591 extends LambdaSequence {

  /** Construct the sequence. */
  public A381591() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> 3)));
  }
}
