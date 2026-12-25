package irvine.oeis.a100;

import irvine.oeis.triangle.StripMatchingTriangle;

/**
 * A100245 Triangle read by rows: T(n,k) is the number of k-matchings in the P_3 X P_n lattice graph.
 * @author Gregory Morse
 */
public class A100245 extends StripMatchingTriangle {
  /** Construct the sequence. */
  public A100245() {
    super(0, 3, false);
  }
}
