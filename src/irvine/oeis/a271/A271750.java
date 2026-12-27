package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A271750 a(1) = 1; a(n+1) = smallest Fibonacci number &gt; a(n) with leading digit equal to the final digit of a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A271750 extends FiniteSequence {

  /** Construct the sequence. */
  public A271750() {
    super(1, FINITE, new Z[0]);
    Z f = Z.ONE;
    Z g = Z.ONE;
    add(f);
    int digit = 1;
    while (digit != 0) {
      final Z t = f.add(g);
      f = g;
      g = t;
      if (Functions.LEADING_DIGIT.i(g) == digit) {
        add(g);
        digit = (int) g.mod(10);
      }
    }
  }
}
