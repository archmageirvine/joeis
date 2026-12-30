package irvine.oeis.a230;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a228.A228085;

/**
 * A230091 Numbers of the form k + wt(k) for exactly two distinct k, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A230091 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230091() {
    super(1, 0, new A228085(), 2);
  }
}
