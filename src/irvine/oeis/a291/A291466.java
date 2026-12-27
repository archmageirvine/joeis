package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a007.A007304;

/**
 * A291466 First of the smallest n consecutive sphenic numbers A007304.
 * @author Georg Fischer, Gregory Morse
 */
public class A291466 extends FiniteSequence {

  /** Construct the sequence. */
  public A291466() {
    super(1, FINITE, new Z[0]);
    // A multiple of 4 cannot be sphenic.
    final A007304 sphenic = new A007304();
    int prev = 0;
    int run = 0;
    int best = 0;
    while (best < 3) {
      final int n = sphenic.next().intValue();
      run = n == prev + 1 ? run + 1 : 1;
      if (run > best) {
        best = run;
        add(Z.valueOf(n + 1 - run));
      }
      prev = n;
    }
  }
}
