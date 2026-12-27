package irvine.oeis.a358;

import irvine.oeis.InverseSequence;
import irvine.oeis.a144.A144261;

/**
 * A358067 a(n) is the smallest m such that A144261(m) = n.
 * @author Gregory Morse
 */
public class A358067 extends InverseSequence {

  /** Construct the sequence. */
  public A358067() {
    super(1, 1, new A144261(), 1);
  }
}
