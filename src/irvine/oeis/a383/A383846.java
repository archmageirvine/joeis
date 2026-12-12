package irvine.oeis.a383;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383846
 * @author Gregory Morse
 */
public class A383846 extends LambdaSequence {

  /** Construct the sequence. */
  public A383846() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> k == 1 ? 1 : 1 + k % 2)));
  }
}
