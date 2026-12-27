package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A178475 Permutations of 12345: Numbers having each of the decimal digits 1,...,5 exactly once, and no other digit.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178475 extends FiniteSequence {

  /** Construct the sequence. */
  public A178475() {
    super(1, FINITE, new Z[0]);
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5});
    int[] p;
    while ((p = perm.next()) != null) {
      add(Permutation.permToZ(p));
    }
  }
}
