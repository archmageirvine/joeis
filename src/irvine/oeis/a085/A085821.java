package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A085821 Smallest prime &gt; A085820(n) ending with A085820(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085821 extends FiniteSequence {

  /** Construct the sequence. */
  public A085821() {
    super(1, FINITE, new Z[0]);
    final A085820 endings = new A085820();
    Z t;
    while ((t = endings.next()) != null) {
      do {
        t = t.add(100);
      } while (!t.isPrime());
      add(t);
    }
  }
}
