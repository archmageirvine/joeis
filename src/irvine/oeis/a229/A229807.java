package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.oeis.a181.A181536;

/**
 * A229807 G.f. satisfies: A(x) = x*exp( Sum_{n&gt;=1} A(sigma(n)*x^n) / n ).
 * @author Gregory Morse
 */
public class A229807 extends A181536 {

  /** Construct the sequence. */
  public A229807() {
    super(k -> Functions.SIGMA1.z(k));
  }
}
