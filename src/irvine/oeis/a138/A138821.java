package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138821 Concatenation of n-th Fibonacci number and n-th prime.
 * @author Gregory Morse
 */
public class A138821 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138821() {
    super(1, new A000040(), (k, n) -> new Z(Functions.FIBONACCI.z(k).toString() + n));
  }
}
