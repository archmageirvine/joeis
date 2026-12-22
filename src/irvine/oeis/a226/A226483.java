package irvine.oeis.a226;

import irvine.oeis.InverseSequence;
import irvine.oeis.a224.A224909;

/**
 * A226483 Smallest m such that A224909(m) = n.
 * @author Gregory Morse
 */
public class A226483 extends InverseSequence {

  /** Construct the sequence. */
  public A226483() {
    super(0, 0, new A224909(), 1);
  }
}
