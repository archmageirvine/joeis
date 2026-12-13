package irvine.oeis.a360;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360268
 * @author Gregory Morse
 */
public class A360268 extends LambdaSequence {

  /** Construct the sequence. */
  public A360268() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> 6)));
  }
}
