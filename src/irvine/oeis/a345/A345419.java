package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A345419 Row 2 of array in A345417.
 * @author Gregory Morse
 */
public class A345419 extends LambdaSequence {

  /** Construct the sequence. */
  public A345419() {
    super(1, n -> A345415.coefficient(Functions.PRIME.z(2), Functions.PRIME.z(n), 1));
  }
}
