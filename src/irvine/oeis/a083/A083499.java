package irvine.oeis.a083;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A083499 a(n) = A083498(n)/n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A083499 extends FiniteSequence {

  /** Construct the sequence. */
  public A083499() {
    super(1, FINITE, new Z[0]);
    final A083498 seq = new A083498();
    int n = 0;
    Z t;
    while ((t = seq.next()) != null) {
      add(t.divide(++n));
    }
  }
}
