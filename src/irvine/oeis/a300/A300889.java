package irvine.oeis.a300;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300889 a(n) is the least positive multiple of n which is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A300889 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300889() {
    super(1, new A300867().skip(1), (n, k) -> k.multiply(n));
  }
}
