package irvine.oeis.a268;

import irvine.oeis.a266.A266489;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A268293 a(n) = A266489(n)/n, for n&gt;=1.
 * @author Gregory Morse
 */
public class A268293 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A268293() {
    super(1, new A266489().skip(1), (n, k) -> k.divide(n));
  }
}
