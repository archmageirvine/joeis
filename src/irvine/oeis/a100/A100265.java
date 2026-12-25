package irvine.oeis.a100;

import irvine.oeis.triangle.StripMatchingTriangle;

/**
 * A100265 Triangle read by rows: T(n,k) is the number of k-matchings in the P_4 X P_n lattice graph.
 * @author Gregory Morse
 */
public class A100265 extends StripMatchingTriangle {
  /** Construct the sequence. */
  public A100265() {
    super(0, 4, false);
  }
}
