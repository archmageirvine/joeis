package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A345420 Row 3 of array in A345417.
 * @author Gregory Morse
 */
public class A345420 extends LambdaSequence {

  /** Construct the sequence. */
  public A345420() {
    super(1, n -> A345415.coefficient(Functions.PRIME.z(3), Functions.PRIME.z(n), 1));
  }
}
