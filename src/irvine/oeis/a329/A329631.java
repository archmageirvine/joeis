package irvine.oeis.a329;

import irvine.oeis.PrimeIndexRows;

/**
 * A329631 Irregular triangle read by rows where row n lists the prime indices of the n-th squarefree number.
 * @author Gregory Morse
 */
public class A329631 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A329631() {
    super(1, PrimeIndexRows::squareFree);
  }
}
