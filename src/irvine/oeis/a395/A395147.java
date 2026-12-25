package irvine.oeis.a395;

import irvine.oeis.recur.ImplicitCoshPower;

/**
 * A395147 a(n) = (2*n)! * [x^(2*n)] C(x)^3, where C(x) satisfies C(x) = cosh( Integral C(x)^4 dx ).
 * @author Gregory Morse
 */
public class A395147 extends ImplicitCoshPower {

  /** Construct the sequence. */
  public A395147() {
    super(4, 3);
  }
}
