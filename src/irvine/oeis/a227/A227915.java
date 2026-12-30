package irvine.oeis.a227;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a228.A228085;

/**
 * A227915 Numbers of the form k + wt(k) for exactly four distinct k, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A227915 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A227915() {
    super(1, 0, new A228085(), 4);
  }
}
