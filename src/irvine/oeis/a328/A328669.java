package irvine.oeis.a328;

import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A328669 Number of Lyndon compositions of n where every pair of adjacent parts (including the last with the first) is relatively prime.
 * @author Gregory Morse
 */
public class A328669 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A328669() {
    super(1, new A328597(), 0);
    super.next(); // Omit the transform placeholder at n=0.
  }
}
