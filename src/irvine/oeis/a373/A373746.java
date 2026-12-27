package irvine.oeis.a373;

import irvine.math.q.Q;

/**
 * A373746 Triangle read by rows: the almost-Riordan array ( 1/(1-x) | 2/((1-x)*(1+x+sqrt(5*x^2-6*x+1))), (1-3*x-sqrt(5*x^2-6*x+1))/(2x) ).
 * @author Gregory Morse
 */
public class A373746 extends A373744 {

  /** Construct the sequence. */
  public A373746() {
    super("1/(1-x)", "2/((1-x)*(1+x+sqrt(5*x^2-6*x+1)))", "2*x/(1-3*x+sqrt(5*x^2-6*x+1))", Q::toZ);
  }
}
