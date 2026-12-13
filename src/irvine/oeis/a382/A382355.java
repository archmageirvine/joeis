package irvine.oeis.a382;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382355 A version of the Josephus problem: a(n) is the surviving integer under the skip-eliminate-skip version of the elimination process.
 * @author Gregory Morse
 */
public class A382355 extends LambdaSequence {

  /** Construct the sequence. */
  public A382355() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> k == 1 ? 2 : 3)));
  }
}
