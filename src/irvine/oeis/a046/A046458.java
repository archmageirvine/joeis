package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a118.A118081;

/**
 * A046458 Positive even integers that are not the sum of two nonprime odd integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046458 extends FiniteSequence {

  /** Construct the sequence. */
  public A046458() {
    super(1, FINITE, new Z[0]);
    final A118081 seq = new A118081();
    Z n;
    while ((n = seq.next()) != null) {
      // The only additional possibility is 1 + (n-1).
      if (n.subtract(1).isPrime()) {
        add(n);
      }
    }
  }
}
