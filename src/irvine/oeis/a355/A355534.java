package irvine.oeis.a355;

import irvine.oeis.PrimeIndexRows;

/**
 * A355534 Irregular triangle read by rows where row n lists the augmented differences of the reversed prime indices of n.
 * @author Gregory Morse
 */
public class A355534 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A355534() {
    super(2, PrimeIndexRows::augmented);
  }
}
