package irvine.oeis.a337;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337191 A version of the Josephus problem: a(n) is the surviving integer under the skip-eliminate-eliminate version of the elimination process.
 * @author Gregory Morse
 */
public class A337191 extends LambdaSequence {

  /** Construct the sequence. */
  public A337191() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> 2 - (k + 1) % 2)));
  }
}
