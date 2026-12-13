package irvine.oeis.a128;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128529 Survivor of the Josephus problem, counting direction reversed after each step.
 * @author Gregory Morse
 */
public class A128529 extends LambdaSequence {

  /** Construct the sequence. */
  public A128529() {
    super(1, n -> Z.valueOf(Josephus.reversingSurvivor(Math.toIntExact(n))));
  }
}
