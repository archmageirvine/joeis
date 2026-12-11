package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;

/**
 * A204713 T(n,k) is the number of (n+1) X (k+1) 0..1 arrays with the permanents of all 2 X 2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204713 extends ConstantPermanentArray {

  /** Construct the sequence. */
  public A204713() {
    super(1, 2, 2, 2);
  }
}
