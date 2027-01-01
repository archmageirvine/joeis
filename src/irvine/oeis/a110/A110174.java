package irvine.oeis.a110;

import irvine.math.function.Functions;

/**
 * A110174 Number of solutions 0&lt;k&lt;n to the equation phi(n) = phi(k) + phi(n-k), where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110174 extends A110173 {

  /** Construct the sequence. */
  public A110174() {
    super(Functions.PHI, false, true);
  }
}
