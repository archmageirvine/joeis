package irvine.oeis.a343;

import irvine.math.function.Functions;

/**
 * A343472 G.f.: 1 + 1!*x/(1 + 2!*x^2/(1 + 3!*x^3/(1 + 4!*x^4/(1 + 5!*x^5/(1 + ...))))).
 * @author Gregory Morse
 */
public class A343472 extends A343468 {

  /** Construct the sequence. */
  public A343472() {
    super(k -> Functions.FACTORIAL.z(k));
  }
}
