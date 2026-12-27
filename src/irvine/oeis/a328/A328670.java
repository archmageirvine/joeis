package irvine.oeis.a328;

import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A328670 Number of aperiodic compositions of n where every pair of adjacent parts (including the last with the first) is relatively prime.
 * @author Gregory Morse
 */
public class A328670 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A328670() {
    super(1, new A328609(), 1);
    super.next(); // Omit the transform placeholder at n=0.
  }
}
