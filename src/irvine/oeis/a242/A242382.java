package irvine.oeis.a242;

import irvine.oeis.a000.A000578;
import irvine.oeis.a225.A225809;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A242382 Lesser of consecutive primes whose average is a perfect cube.
 * @author Gregory Morse
 */
public class A242382 extends A225809 {

  /** Construct the sequence. */
  public A242382() {
    super(new SimpleTransformSequence(1, new A000578(), v -> v.multiply2()));
  }
}
