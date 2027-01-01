package irvine.oeis.a346;

import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346122 n times the n-th digit of the decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A346122 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346122() {
    super(1, new A000796(), (n, v) -> v.multiply(n));
  }
}
