package irvine.oeis.a230;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a228.A228085;

/**
 * A230092 Numbers of the form k + wt(k) for exactly three distinct k, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A230092 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230092() {
    super(1, 0, new A228085(), 3);
  }
}
