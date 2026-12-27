package irvine.oeis.a389;

import irvine.math.q.Q;

/**
 * A389709 Triangle read by rows: denominators of the almost-Riordan array ( (1 - x + sqrt(1 - 2*x))/(1 - 2*x + (1 - x)*sqrt(1 - 2*x)) | 2/(1 - 2*x + (1 - x)*sqrt(1 - 2*x)), 2*(1 - x - sqrt(1 - 2*x))/x ).
 * @author Gregory Morse
 */
public class A389709 extends A389708 {

  /** Construct the sequence. */
  public A389709() {
    super(Q::den);
  }
}
