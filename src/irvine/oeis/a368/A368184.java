package irvine.oeis.a368;

import irvine.oeis.InverseSequence;

/**
 * A368184
 * @author Gregory Morse
 */
public class A368184 extends InverseSequence {

  /** Construct the sequence. */
  public A368184() {
    super(0, 0, new A368183().skip(), 1);
  }
}
