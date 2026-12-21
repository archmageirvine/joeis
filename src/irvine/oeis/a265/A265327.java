package irvine.oeis.a265;

import irvine.oeis.InverseSequence;
import irvine.oeis.a238.A238324;

/**
 * A265327 Smallest m such that A238324(m) = n.
 * @author Gregory Morse
 */
public class A265327 extends InverseSequence {

  /** Construct the sequence. */
  public A265327() {
    super(1, 1, new A238324(), 1);
  }
}
