package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A192483 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(x)^A003188(n) where A003188(n) = n XOR floor(n/2).
 * @author Gregory Morse
 */
public class A192483 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A192483() {
    super((k, s) -> RING.pow(s, Functions.GRAY_ENCODE.z(k)));
  }
}
