package irvine.oeis.a240;

import irvine.oeis.InverseSequence;

/**
 * A240990 Smallest integer m such that A240923(m) = n.
 * @author Gregory Morse
 */
public class A240990 extends InverseSequence {

  /** Construct the sequence. */
  public A240990() {
    super(0, 0, new A240923());
  }
}
