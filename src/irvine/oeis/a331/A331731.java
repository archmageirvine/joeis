package irvine.oeis.a331;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331731 Odd part of A331595(n), where A331595(n) = gcd(A122111(n), A241909(n)).
 * @author Gregory Morse
 */
public class A331731 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331731() {
    super(1, new A331595(), DirectSequence.create(new A000265())::a);
  }
}
