package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A286334 The smallest number a such that there exists an integer b such that a/b is equal to n% rounded to the nearest percent.
 * @author Georg Fischer, Gregory Morse
 */
public class A286334 extends FiniteSequence {

  /** Construct the sequence. */
  public A286334() {
    super(0, FINITE, new Z[0]);
    add(Z.ZERO);
    for (int n = 1; n <= 100; ++n) {
      // (2n-1)b <= 200a < (2n+1)b. Try the smallest possible b.
      int a = 1;
      while ((2 * n - 1) * (200 * a / (2 * n + 1) + 1) > 200 * a) {
        ++a;
      }
      add(Z.valueOf(a));
    }
  }
}
