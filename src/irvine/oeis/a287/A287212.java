package irvine.oeis.a287;

import irvine.oeis.a285.A285885;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287212 Ulam numbers k such that k/3 is also an Ulam number.
 * @author Gregory Morse
 */
public class A287212 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287212() {
    super(1, new A285885(), n -> n.multiply(3));
  }
}
