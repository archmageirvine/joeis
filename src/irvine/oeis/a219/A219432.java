package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a003.A003586;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219432 Least 3-smooth number k such that prime(n)*k - 1 is prime.
 * @author Gregory Morse
 */
public class A219432 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219432() {
    super(1, new A000040(), p -> {
      final A003586 smooth = new A003586();
      Z k;
      do {
        k = smooth.next();
      } while (!p.multiply(k).subtract(1).isProbablePrime());
      return k;
    });
  }
}
