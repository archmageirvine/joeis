package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A166550 Numbers n with property that n^2 and n-th prime have the same sum of digits.
 * @author Gregory Morse
 */
public class A166550 extends FilterSequence {

  /** Construct the sequence. */
  public A166550() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n.square()).equals(Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n))));
  }
}
