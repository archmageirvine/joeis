package irvine.oeis.a257;

import irvine.oeis.InverseSequence;
import irvine.oeis.a248.A248756;

/**
 * A257078 Smallest number m such that A248756(m) = n.
 * @author Gregory Morse
 */
public class A257078 extends InverseSequence {

  /** Construct the sequence. */
  public A257078() {
    super(1, new A248756());
  }
}
