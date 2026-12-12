package irvine.oeis.a168;

import irvine.oeis.a167.A167707;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168045 a(n) = A167707(n) + n.
 * @author Gregory Morse
 */
public class A168045 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168045() {
    super(1, new A167707(), (n, k) -> k.add(n));
  }
}
