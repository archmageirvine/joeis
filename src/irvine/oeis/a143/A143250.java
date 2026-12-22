package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A143250 Reverse binary expansion of the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A143250 extends LambdaSequence {

  /** Construct the sequence. */
  public A143250() {
    super(1, n -> Functions.REVERSE.z(2, Functions.FIBONACCI.z(n)));
  }
}
