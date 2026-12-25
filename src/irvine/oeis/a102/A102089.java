package irvine.oeis.a102;

import irvine.oeis.triangle.StripMatchingTriangle;

/**
 * A102089 Triangle read by rows: T(n,k) is the number of k-matchings in the C_n X P_3 graph (C_n is the cycle graph on n vertices and P_3 is the path graph on 3 vertices).
 * @author Gregory Morse
 */
public class A102089 extends StripMatchingTriangle {
  /** Construct the sequence. */
  public A102089() {
    super(2, 3, true);
  }
}
