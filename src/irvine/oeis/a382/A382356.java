package irvine.oeis.a382;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382356
 * @author Gregory Morse
 */
public class A382356 extends LambdaSequence {

  /** Construct the sequence. */
  public A382356() {
    super(1, n -> Z.valueOf(Josephus.firstRank(Math.toIntExact(n), k -> k == 1 ? 2 : 3)));
  }
}
