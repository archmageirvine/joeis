package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A309737 Base conversion sequence: a(1) = 1; a(n) is the concatenation of all the previous terms, evaluated in base n-1, written in base n.
 * @author Georg Fischer, Gregory Morse
 */
public class A309737 extends FiniteSequence {

  /** Construct the sequence. */
  public A309737() {
    super(1, FINITE, new Z[0]);
    add(Z.ONE);
    add(Z.ONE);
    final StringBuilder digits = new StringBuilder("11");
    for (int n = 3; n <= 10; ++n) {
      final String t = new Z(digits, n - 1).toString(n);
      add(new Z(t));
      digits.append(t);
    }
  }
}
