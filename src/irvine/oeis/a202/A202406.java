package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;

/**
 * A202406 T(n,k)=Number of (n+2)X(k+2) binary arrays avoiding patterns 000 and 010 in rows and columns.
 * @author Gregory Morse
 */
public class A202406 extends BinaryPairAvoidanceArray {

  /** Construct the sequence. */
  public A202406() {
    super(2, false);
  }
}
