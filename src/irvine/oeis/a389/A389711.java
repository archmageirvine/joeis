package irvine.oeis.a389;

import irvine.math.q.Q;

/**
 * A389711 Triangle read by rows: denominators of the almost-Riordan array ( (3*x - 2 - 2*sqrt(1 - x))/(-x^2 + 5*x - 2 + 2*(x - 1)*sqrt(1 - x)) | 4/(2*(1 - x)*sqrt(1 - x) + x^2 - 5*x + 2), (8 - 4*x - 8*sqrt(1 - x))/x ).
 * @author Gregory Morse
 */
public class A389711 extends A389710 {

  /** Construct the sequence. */
  public A389711() {
    super(Q::den);
  }
}
