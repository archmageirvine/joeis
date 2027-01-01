package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138822 Concatenation of n-th prime and n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A138822 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138822() {
    super(1, new A000040(), (k, n) -> new Z(n.toString() + Functions.FIBONACCI.z(k)));
  }
}
