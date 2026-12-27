package irvine.oeis.a369;

import irvine.oeis.FilterPositionSequence;

/**
 * A369656 Numbers k such that k' is odd and also k'' is odd, where k' stands for the arithmetic derivative of k, A003415(k).
 * @author Gregory Morse
 */
public class A369656 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A369656() {
    super(0, new A369655(), 1);
  }
}
