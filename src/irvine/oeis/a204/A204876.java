package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;

/**
 * A204876 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays with the permanents of all 2 X 2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204876 extends ConstantPermanentArray {

  /** Construct the sequence. */
  public A204876() {
    super(1, 2, 2, 4);
  }
}
