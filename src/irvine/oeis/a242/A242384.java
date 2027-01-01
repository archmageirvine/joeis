package irvine.oeis.a242;

import irvine.oeis.a000.A000290;
import irvine.oeis.a225.A225809;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A242384 Lesser of consecutive primes whose sum is of the form k*(k+2), for some integer k.
 * @author Gregory Morse
 */
public class A242384 extends A225809 {

  /** Construct the sequence. */
  public A242384() {
    super(new SimpleTransformSequence(1, new A000290(), v -> v.subtract(1)));
  }
}
