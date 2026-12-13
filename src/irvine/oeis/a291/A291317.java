package irvine.oeis.a291;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A291317
 * @author Gregory Morse
 */
public class A291317 extends LambdaSequence {

  /** Construct the sequence. */
  public A291317() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> (long) k + 1)));
  }
}
