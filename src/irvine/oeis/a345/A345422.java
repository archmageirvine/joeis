package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A345422 Row 5 of array in A345417.
 * @author Gregory Morse
 */
public class A345422 extends LambdaSequence {

  /** Construct the sequence. */
  public A345422() {
    super(1, n -> A345415.coefficient(Functions.PRIME.z(5), Functions.PRIME.z(n), 1));
  }
}
