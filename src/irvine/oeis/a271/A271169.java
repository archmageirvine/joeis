package irvine.oeis.a271;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A271169 Number of ordered ways to write n as s^5 + t^5 + 2*u^5 + 3*v^5 + 4*w^5 + 5*x^5 + 7*y^5 + 14*z^5, where s,t,u,v,w,x,y,z are nonnegative integers with s &lt;= t.
 * @author Gregory Morse
 */
public class A271169 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A271169() {
    super(0, 2, k -> k.pow(5), k -> k.pow(5).multiply(2), k -> k.pow(5).multiply(3), k -> k.pow(5).multiply(4), k -> k.pow(5).multiply(5), k -> k.pow(5).multiply(7), k -> k.pow(5).multiply(14));
  }
}
