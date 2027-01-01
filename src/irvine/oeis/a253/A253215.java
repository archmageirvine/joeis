package irvine.oeis.a253;

import irvine.oeis.a139.A139795;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253215 a(n) is the greatest positive integer m such that phi(m) &lt;= n where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A253215 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253215() {
    super(1, new A139795().skip(1), k -> k.subtract(1));
  }
}
