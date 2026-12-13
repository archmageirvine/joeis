package irvine.oeis.a291;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A291317 A variation of the Josephus problem: a(n) is the surviving integer under the following elimination process. Arrange 1,2,3,...,n in a circle, increasing clockwise. Starting with i=1, at k-th stage, move k places clockwise and delete the current number.
 * @author Gregory Morse
 */
public class A291317 extends LambdaSequence {

  /** Construct the sequence. */
  public A291317() {
    super(1, n -> Z.valueOf(Josephus.eliminated(Math.toIntExact(n), Math.toIntExact(n), k -> (long) k + 1)));
  }
}
