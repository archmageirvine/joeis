package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A165245 Nonprimes with all digits distinct, all digits prime, and a nonprime number of digits.
 * @author Georg Fischer
 */
public class A165245 extends FiniteSequence {

  /** Construct the sequence. */
  public A165245() {
    super(1, FINITE, new Z[0]);
    // One prime digit is prime, and lengths two and three are prime.
    final Permutation perm = Permutation.permuter(2357);
    int[] p;
    while ((p = perm.next()) != null) {
      final Z t = Permutation.permToZ(p);
      if (!t.isProbablePrime()) {
        add(t);
      }
    }
  }
}
