package irvine.oeis.a184;

import irvine.oeis.BlockSumProfileArray;

/**
 * A184231 T(n,k)=Half the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock diagonal sum differing from its antidiagonal sum by more than 3.
 * @author Gregory Morse
 */
public class A184231 extends BlockSumProfileArray {

  /** Construct the sequence. */
  public A184231() {
    super(3, 0, 1, 2);
  }
}
