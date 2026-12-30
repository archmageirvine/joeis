package irvine.oeis.a080;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080302 a(n) = A080292(n)/3.
 * @author Gregory Morse
 */
public class A080302 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080302() {
    super(1, new A080292().skip(1), k -> k.divide(3));
  }
}
