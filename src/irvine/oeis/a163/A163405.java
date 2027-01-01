package irvine.oeis.a163;

import irvine.oeis.a141.A141468;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163405 a(n) = (n-th nonprime) + (number of bits in binary expansion of n-th nonprime).
 * @author Gregory Morse
 */
public class A163405 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163405() {
    super(1, new A141468(), n -> n.add(Math.max(1, n.bitLength())));
  }
}
