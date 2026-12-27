package irvine.oeis.a336;

import irvine.oeis.a002.A002895;
import irvine.oeis.gf.FactorialSquareTransform;

/**
 * A336639 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = 1 / BesselJ(0,2*sqrt(x))^4.
 * @author Gregory Morse
 */
public class A336639 extends FactorialSquareTransform {

  /** Construct the sequence. */
  public A336639() {
    super(new A002895(), false);
  }
}
