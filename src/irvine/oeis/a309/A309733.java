package irvine.oeis.a309;

import irvine.oeis.SparseRationalProductSequence;

/**
 * A309733 Expansion of Product_{k&gt;=1} 1/(1 - x^k/(1 - x^(2*k))).
 * @author Gregory Morse
 */
public class A309733 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A309733() {
    super(0, new int[] {0, -1}, new int[] {-1, -1});
  }
}
