package irvine.oeis.a336;

import irvine.oeis.a002.A002893;
import irvine.oeis.gf.FactorialSquareTransform;

/**
 * A336638 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = 1 / BesselJ(0,2*sqrt(x))^3.
 * @author Gregory Morse
 */
public class A336638 extends FactorialSquareTransform {

  /** Construct the sequence. */
  public A336638() {
    super(new A002893(), false);
  }
}
