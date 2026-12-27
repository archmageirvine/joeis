package irvine.oeis.a125;

import irvine.oeis.a124.A124983;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A125020 a(n) = (A124983(n)-1)/4.
 * @author Gregory Morse
 */
public class A125020 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A125020() {
    super(1, new A124983(), t -> t.subtract(1).divide(4));
  }
}
