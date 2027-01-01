package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a003.A003586;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219433 a(n) is the smallest 3-smooth number such that prime(n)*a(n) + 1 is prime.
 * @author Gregory Morse
 */
public class A219433 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219433() {
    super(1, new A000040(), p -> {
      final A003586 smooth = new A003586();
      Z k;
      do {
        k = smooth.next();
      } while (!p.multiply(k).add(1).isProbablePrime());
      return k;
    });
  }
}
