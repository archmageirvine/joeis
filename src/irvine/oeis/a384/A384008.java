package irvine.oeis.a384;

import irvine.oeis.PrimeIndexRows;

/**
 * A384008 Irregular triangle read by rows where row n lists the first differences of the 0-prepended prime indices of the n-th squarefree number.
 * @author Gregory Morse
 */
public class A384008 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A384008() {
    super(1, p -> differences(squareFree(p), true));
  }
}
