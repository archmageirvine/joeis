package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A166546 Natural numbers n such that d(n) + 1 is prime.
 * @author Gregory Morse
 */
public class A166546 extends FilterSequence {

  /** Construct the sequence. */
  public A166546() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).add(1).isProbablePrime());
  }
}
