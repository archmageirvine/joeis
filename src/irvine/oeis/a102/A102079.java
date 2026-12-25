package irvine.oeis.a102;

import irvine.oeis.triangle.StripMatchingTriangle;

/**
 * A102079 Triangle read by rows: T(n,k) is the number of k-matchings in the C_n X P_2 graph (C_n is the cycle graph on n vertices and P_2 is the path graph on 2 vertices).
 * @author Gregory Morse
 */
public class A102079 extends StripMatchingTriangle {
  /** Construct the sequence. */
  public A102079() {
    super(2, 2, true);
  }
}
