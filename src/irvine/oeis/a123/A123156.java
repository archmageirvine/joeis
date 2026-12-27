package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A123156 a(n) = 10*n in base n+1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A123156 extends FiniteSequence {

  /** Construct the sequence. */
  public A123156() {
    super(1, FINITE, new Z[0]);
    // For n >= 19 the second digit is n-9 >= 10.
    for (int n = 1; n <= 18; ++n) {
      add(new Z(Integer.toString(10 * n, n + 1)));
    }
  }
}
