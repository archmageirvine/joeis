package irvine.oeis.a078;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078139 Primes which cannot be written as sum of squares&gt;1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078139 extends FiniteSequence {

  /** Construct the sequence. */
  public A078139() {
    super(1, FINITE, new Z[0]);
    final A078135 seq = new A078135();
    Z n;
    while ((n = seq.next()) != null) {
      if (n.isPrime()) {
        add(n);
      }
    }
  }
}
