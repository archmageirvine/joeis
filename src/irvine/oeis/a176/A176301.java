package irvine.oeis.a176;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001358;

/**
 * A176301 Numbers k such that the k-th semiprime + 2 is prime.
 * @author Gregory Morse
 */
public class A176301 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A176301() {
    super(1, 1, new A001358(), (k, v) -> v.add(2).isProbablePrime());
  }
}
