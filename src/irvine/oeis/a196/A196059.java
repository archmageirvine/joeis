package irvine.oeis.a196;

import irvine.oeis.a182.A182907;

/**
 * A196059 Triangle read by rows: T(n,k) is the number of pairs of nodes at distance k in the rooted tree having Matula-Goebel number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A196059 extends A182907 {

  /** Construct the sequence. */
  public A196059() {
    super(2, t -> histogram(1, t.distances()));
  }
}
