package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;

/**
 * A204763 T(n,k)=Number of (n+1)X(k+1) 0..5 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204763 extends ConstantPermanentArray {

  /** Construct the sequence. */
  public A204763() {
    super(1, 2, 2, 6);
  }
}
