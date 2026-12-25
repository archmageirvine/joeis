package irvine.oeis.a395;

import irvine.oeis.recur.ImplicitCoshPower;

/**
 * A395173 a(n) = (2*n)! * [x^(2*n)] C(x)^2, where C(x) satisfies C(x) = cosh( Integral C(x)^5 dx ).
 * @author Gregory Morse
 */
public class A395173 extends ImplicitCoshPower {

  /** Construct the sequence. */
  public A395173() {
    super(5, 2);
  }
}
