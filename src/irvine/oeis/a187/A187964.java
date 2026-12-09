package irvine.oeis.a187;

import irvine.oeis.MonotoneSquareSumArray;

/**
 * A187964 T(n,k)=Half the number of (n+2)X(k+2) binary arrays with no 3X3 subblock having a sum equal to any horizontal or vertical neighbor 3X3 subblock sum.
 * @author Gregory Morse
 */
public class A187964 extends MonotoneSquareSumArray {

  /** Construct the sequence. */
  public A187964() {
    super(1, 3, 3, 2, true, true);
  }
}
