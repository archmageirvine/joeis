package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a233.A233271;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257800 Sequence A233271 reduced modulo 2: a(n) = A000035(A233271(n)); the parity of each term in the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A257800 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257800() {
    super(0, new A233271(), n -> n.isEven() ? Z.ZERO : Z.ONE);
  }
}
