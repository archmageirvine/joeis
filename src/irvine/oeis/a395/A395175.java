package irvine.oeis.a395;

import irvine.oeis.recur.ImplicitCoshPower;

/**
 * A395175 a(n) = (2*n)! * [x^(2*n)] C(x)^4, where C(x) satisfies C(x) = cosh( Integral C(x)^5 dx ).
 * @author Gregory Morse
 */
public class A395175 extends ImplicitCoshPower {

  /** Construct the sequence. */
  public A395175() {
    super(5, 4);
  }
}
