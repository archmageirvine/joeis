package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A159051 Numbers n such that Fibonacci(n-2) is divisible by n.
 * @author Gregory Morse
 */
public class A159051 extends FilterSequence {

  /** Construct the sequence. */
  public A159051() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> Functions.FIBONACCI.z(n.subtract(2)).mod(n).equals(Z.valueOf(0)));
  }
}
