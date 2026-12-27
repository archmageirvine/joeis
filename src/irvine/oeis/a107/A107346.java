package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a178.A178475;

/**
 * A107346 Differences between successive permutations of 1,2,3,4,5 regarded as decimal numbers arranged in increasing order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A107346 extends FiniteSequence {

  /** Construct the sequence. */
  public A107346() {
    super(1, FINITE, new Z[0]);
    final A178475 seq = new A178475();
    Z prev = seq.next();
    Z t;
    while ((t = seq.next()) != null) {
      add(t.subtract(prev));
      prev = t;
    }
  }
}
