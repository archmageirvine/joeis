package irvine.oeis.a357;

import irvine.oeis.gf.GfSequence;

/**
 * A357642 Number of even-length integer compositions of 2n whose half-alternating sum is 0.
 * @author Gregory Morse
 */
public class A357642 extends GfSequence {

  /** Construct the sequence. */
  public A357642() {
    super(0, "3/2+((1-2*x)^2/sqrt(1-4*x)-sqrt(1+4*x^2))/(4*x)");
  }
}
