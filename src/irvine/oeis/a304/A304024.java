package irvine.oeis.a304;

import irvine.oeis.a303.A303500;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304024 a(n) is the largest integer with n digits in base 3/2.
 * @author Gregory Morse
 */
public class A304024 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304024() {
    super(0, new A304025(), A303500::expand);
  }
}
