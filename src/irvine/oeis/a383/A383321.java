package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A383321 a(n) = Fibonacci(A383320(n)).
 * @author Gregory Morse
 */
public class A383321 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A383321() {
    super(1, new A383320(), v -> Functions.FIBONACCI.z(v));
  }
}
