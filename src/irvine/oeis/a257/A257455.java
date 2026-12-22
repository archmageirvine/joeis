package irvine.oeis.a257;

import irvine.oeis.InverseSequence;

/**
 * A257455 Smallest m such that A257339(m) = n.
 * @author Gregory Morse
 */
public class A257455 extends InverseSequence {

  /** Construct the sequence. */
  public A257455() {
    super(1, 1, new A257339(), 1);
  }
}
