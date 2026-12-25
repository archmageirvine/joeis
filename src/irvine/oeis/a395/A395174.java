package irvine.oeis.a395;

import irvine.oeis.recur.ImplicitCoshPower;

/**
 * A395174 a(n) = (2*n)! * [x^(2*n)] C(x)^3, where C(x) satisfies C(x) = cosh( Integral C(x)^5 dx ).
 * @author Gregory Morse
 */
public class A395174 extends ImplicitCoshPower {

  /** Construct the sequence. */
  public A395174() {
    super(5, 3);
  }
}
