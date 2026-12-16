package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a233.A233271;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257799 Parity of binary weight of each term in the infinite trunk of inverted binary beanstalk: a(n) = A010060(A233271(n)).
 * @author Gregory Morse
 */
public class A257799 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257799() {
    super(0, new A233271(), n -> Z.valueOf(n.bitCount() & 1));
  }
}
