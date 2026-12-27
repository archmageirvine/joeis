package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.FiniteSequence;

/**
 * A399307 The periodic cycle of 23 in the "Lucas-Collatz" function: a(0)=23; for n&gt;0, if a(n-1) is Lucas-odd (A399306), then a(n)=2*a(n-1); if a(n-1) is Lucas-even (A399305), then a(n) is the integer whose minimal Lucas representation (A130310) results from removing the final 0 of A130310(a(n-1)).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A399307 extends FiniteSequence {

  /** Construct the sequence. */
  public A399307() {
    super(0, FINITE, new Z[0]);
    final DirectSequence map = DirectSequence.create(1, new A399721());
    final Z start = Z.valueOf(23);
    Z t = start;
    do {
      add(t);
      t = map.a(t);
    } while (!t.equals(start));
  }
}
