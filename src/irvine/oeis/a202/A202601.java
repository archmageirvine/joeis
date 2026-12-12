package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;

/**
 * A202601 T(n,k)=Number of (n+2)X(k+2) binary arrays avoiding patterns 001 and 000 in rows and columns.
 * @author Gregory Morse
 */
public class A202601 extends BinaryPairAvoidanceArray {

  /** Construct the sequence. */
  public A202601() {
    super(1, false);
  }
}
