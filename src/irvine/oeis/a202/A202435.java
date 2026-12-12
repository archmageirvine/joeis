package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;

/**
 * A202435 T(n,k)=Number of (n+2)X(k+2) binary arrays avoiding patterns 000 and 001 in rows, columns and nw-to-se diagonals.
 * @author Gregory Morse
 */
public class A202435 extends BinaryPairAvoidanceArray {

  /** Construct the sequence. */
  public A202435() {
    super(1, true);
  }
}
