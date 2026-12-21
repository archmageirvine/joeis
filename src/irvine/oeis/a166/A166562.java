package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A166562 Numbers k such that prime(k) - k - 1 is prime.
 * @author Gregory Morse
 */
public class A166562 extends FilterSequence {

  /** Construct the sequence. */
  public A166562() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).subtract(n).subtract(1).isProbablePrime());
  }
}
