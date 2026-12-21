package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.SquareConcatenationSequence;

/**
 * A243091 Least number k &gt; n such that n concatenated with k is a perfect square.
 * @author Gregory Morse
 */
public class A243091 extends LambdaSequence {

  /** Construct the sequence. */
  public A243091() {
    super(0, n -> SquareConcatenationSequence.successor(Z.valueOf(n)));
  }
}
