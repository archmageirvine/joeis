package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257808 a(n) = number of nonzero even numbers in range 0 .. n of A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A257808 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257808() {
    super(0, new A257807(), (n, k) -> Z.valueOf(n).subtract(k));
  }
}
