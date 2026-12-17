package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A171806 Number of 5 X 5 permutation matrices such that the n-th matrix power is the least nonnegative power that gives the identity matrix.
 * @author Georg Fischer, Gregory Morse
 */
public class A171806 extends FiniteSequence {

  protected A171806(final int sign, final boolean trace) {
    super(trace ? 0 : 1, FINITE, new Z[0]);
    final Permutation perm = new Permutation(5);
    final int[] counts = new int[7];
    int last = 0;
    int[] p;
    while ((p = perm.next()) != null) {
      if (sign == 0 || Permutation.isEven(p) == (sign > 0)) {
        final int k = trace ? Permutation.fixedPoints(p) : Permutation.order(p).intValueExact();
        ++counts[k];
        last = Math.max(last, k);
      }
    }
    for (int k = getOffset(); k <= (trace ? 5 : last); ++k) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A171806() {
    this(0, false);
  }
}
