package irvine.oeis.a241;

import irvine.oeis.InverseSequence;
import irvine.oeis.a229.A229037;

/**
 * A241752 Smallest number m such that A229037(m) = n.
 * @author Gregory Morse
 */
public class A241752 extends InverseSequence {

  /** Construct the sequence. */
  public A241752() {
    super(1, new A229037());
  }
}
