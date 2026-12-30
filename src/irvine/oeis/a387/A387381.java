package irvine.oeis.a387;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A387381 Least prime p such that p+x_1, ..., p+x_1+...+x_k are prime, where (x_1, ..., x_k) is the n-th composition in graded reverse lexicographic order ("standard order", see A066099); or 0 if no such prime exists.
 * @author Gregory Morse
 */
public class A387381 extends CompositionPartSequence {

  // If the shifts cover all residues modulo p, only a start <= p can work.
  static int obstruction(final int[] shifts) {
    for (int p = 2; p <= shifts.length; p = Functions.NEXT_PRIME.i(p)) {
      final BitSet residues = new BitSet();
      for (final int s : shifts) {
        residues.set(s % p);
      }
      if (residues.cardinality() == p) {
        return p;
      }
    }
    return 0;
  }

  private static Z least(final int[] parts) {
    final int[] shifts = new int[parts.length + 1];
    for (int i = 0; i < parts.length; ++i) {
      shifts[i + 1] = shifts[i] + parts[i];
    }
    final int bound = obstruction(shifts);
    for (Z p = Z.TWO; bound == 0 || p.compareTo(bound) <= 0; p = Functions.NEXT_PRIME.z(p)) {
      int k = parts.length;
      while (k > 0 && Predicates.PRIME.is(p.add(shifts[k]))) {
        --k;
      }
      if (k == 0) {
        return p;
      }
    }
    return Z.ZERO;
  }

  /** Construct the sequence. */
  public A387381() {
    super(0, 0, A387381::least);
  }
}
