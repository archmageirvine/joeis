package irvine.oeis.a257;

import irvine.oeis.InverseSequence;

/**
 * A257456 Smallest m, such that A257340(m) = n.
 * @author Gregory Morse
 */
public class A257456 extends InverseSequence {

  /** Construct the sequence. */
  public A257456() {
    super(1, new A257340());
  }
}
