package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381051 A version of the Josephus problem: a(n) is the surviving integer under the eliminate-skip-eliminate version of the elimination process.
 * @author Gregory Morse
 */
public class A381051 extends LambdaSequence {

  /** Construct the sequence. */
  public A381051() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> 1 + (k + 1) % 2)));
  }
}
