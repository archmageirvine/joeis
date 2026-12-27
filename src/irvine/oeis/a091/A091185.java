package irvine.oeis.a091;

import irvine.oeis.a090.A090938;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091185 a(n) = A090938(n)/n.
 * @author Gregory Morse
 */
public class A091185 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091185() {
    super(1, new A090938(), (n, v) -> v.divide(n));
  }
}
