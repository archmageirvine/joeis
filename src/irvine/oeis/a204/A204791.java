package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;

/**
 * A204791 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204791 extends ConstantPermanentArray {

  /** Construct the sequence. */
  public A204791() {
    super(1, 2, 2, 8);
  }
}
