package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a010.A010354;

/**
 * A180015 List of Armstrong (narcissistic) numbers in base 8 that are prime (written in base 10).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A180015 extends FiniteSequence {

  /** Construct the sequence. */
  public A180015() {
    super(1, FINITE, new Z[0]);
    final A010354 seq = new A010354();
    Z n;
    while ((n = seq.next()) != null) {
      if (n.isPrime()) {
        add(n);
      }
    }
  }
}
