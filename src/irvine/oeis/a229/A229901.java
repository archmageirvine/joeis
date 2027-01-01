package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.a181.A181536;

/**
 * A229901 G.f. satisfies: A(x) = x*exp( Sum_{n&gt;=1} A(2^n*x^n) / n ).
 * @author Gregory Morse
 */
public class A229901 extends A181536 {

  /** Construct the sequence. */
  public A229901() {
    super(k -> Z.ONE.shiftLeft(k));
  }
}
