package irvine.oeis.a391;

import irvine.oeis.FilterPositionSequence;

/**
 * A391845 Numbers k such that the least prime not dividing the arithmetic derivative of k is equal to the least prime dividing k.
 * @author Gregory Morse
 */
public class A391845 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A391845() {
    super(1, new A391844(), 1);
  }
}
