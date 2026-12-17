package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A177081 Numbers of the form x^x, where x equals the number of digits in the number.
 * @author Georg Fischer
 */
public class A177081 extends FiniteSequence {

  /** Construct the sequence. */
  public A177081() {
    super(1, FINITE, new Z[0]);
    // For x >= 10, x^x >= 10^x.
    for (int x = 1; x < 10; ++x) {
      final Z n = Z.valueOf(x).pow(x);
      if (n.toString().length() == x) {
        add(n);
      }
    }
  }
}
