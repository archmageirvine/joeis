package irvine.oeis.a338;

import irvine.math.function.Functions;

/**
 * A338865 Triangle T(n,k) defined by Sum_{k=1..n} T(n,k)*u^k*x^n/n! = Product_{j&gt;0} ( exp(j*x^j/(1 - x^j)) )^u.
 * @author Gregory Morse
 */
public class A338865 extends A338864 {

  /** Construct the sequence. */
  public A338865() {
    super(Functions.SIGMA1);
  }
}
