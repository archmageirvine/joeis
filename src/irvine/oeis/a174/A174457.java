package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A174457 Infinitely refactorable numbers: numbers k such that each iteration under the map x -&gt; A000005(x) produces a divisor of k.
 * @author Gregory Morse
 */
public class A174457 extends FilterSequence {

  /** Construct the sequence. */
  public A174457() {
    super(1, new A000027(), n -> {
      Z d = n;
      while (d.compareTo(Z.TWO) > 0) {
        d = Functions.SIGMA0.z(d);
        if (!n.mod(d).isZero()) {
          return false;
        }
      }
      return true;
    });
  }
}
