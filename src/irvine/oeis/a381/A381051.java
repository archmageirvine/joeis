package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381051
 * @author Gregory Morse
 */
public class A381051 extends LambdaSequence {

  /** Construct the sequence. */
  public A381051() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> 1 + (k + 1) % 2)));
  }
}
