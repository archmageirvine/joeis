package irvine.oeis.a077;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002808;

/**
 * A077015 a(1) = 1, continue by multiplying by the smallest composite number and then dividing by the smallest prime not used earlier and taking the integer part at every step.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A077015 extends FiniteSequence {

  /** Construct the sequence. */
  public A077015() {
    super(1, FINITE, 1);
    final Sequence primes = new A000040();
    final Sequence composites = new A002808();
    Z t = Z.ONE;
    while (true) {
      t = t.multiply(composites.next());
      add(t);
      t = t.divide(primes.next());
      if (t.isZero()) {
        return;
      }
      add(t);
    }
  }
}
