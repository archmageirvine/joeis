package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a224.A224486;

/**
 * A362140 Numbers k in A224486 for which the arithmetic derivative k' (A003415) is also in A224486.
 * @author Gregory Morse
 */
public class A362140 extends FilterSequence {

  /** Construct the sequence. */
  public A362140() {
    super(1, new A224486(), n -> {
      final Z d = Functions.ARD.z(n);
      final Z m = d.multiply2().add(1);
      return !d.isZero() && Z.TWO.modPow(d, m).add(1).equals(m);
    });
  }
}
