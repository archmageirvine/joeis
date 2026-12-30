package irvine.oeis.a005;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A005950 Theta series of 18-dimensional lattice associated with Sp_4(4), with det 256 and minimal norm 3.
 * @author Gregory Morse
 */
public class A005950 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A005950() {
    // Sum c_j theta_3^(18-4j) F^j, where F = q psi(q^2)^4 generates sigma on odd indices.
    super(0, 1, new int[] {0, 1, 2, 3}, new long[] {1, -36, 396, -960},
      "[1,-36;2,90;4,-36]", "[1,-28;2,66;4,-20]", "[1,-20;2,42;4,-4]", "[1,-12;2,18;4,12]");
  }
}
