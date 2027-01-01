package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.oeis.a113.A113222;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111141 GCD(F(n),A113222(n)), where F(n) is n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A111141 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111141() {
    super(1, new A113222(), (n, v) -> Functions.FIBONACCI.z(n).gcd(v));
  }
}
