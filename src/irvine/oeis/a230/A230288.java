package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A230288 Sum of two digits touching a comma = difference between the two terms separated by that comma; start with a(0)=0, a(1)=5. If there is a choice, choose the smaller value for a(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A230288 extends FiniteSequence {

  /** Construct the sequence. */
  public A230288() {
    super(0, FINITE, new Z[0]);
    add(Z.ZERO);
    int n = 5;
    while (true) {
      add(Z.valueOf(n));
      int k = n + 1;
      while (k <= n + 18 && k - n != n % 10 + Functions.LEADING_DIGIT.i(k)) {
        ++k;
      }
      if (k > n + 18) {
        return;
      }
      n = k;
    }
  }
}
