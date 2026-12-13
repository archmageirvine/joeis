package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A328619 Inverse permutation to A328618.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A328619 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A328619() {
    super(1, (p, e) -> {
      if (is2(p)) {
        return p.pow(e);
      }
      final Z exponent = Z.valueOf(e);
      final Z r = exponent.mod(p);
      // The forward map doubles the residue and leaves the quotient unchanged.
      return p.pow(exponent.subtract(r).add(r.multiply(p.add(1).divide2()).mod(p)));
    });
  }
}
