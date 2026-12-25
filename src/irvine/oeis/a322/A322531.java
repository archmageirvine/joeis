package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A322531 Heinz numbers of integer partitions whose parts all have the same number of prime factors (counted with or without multiplicity) and whose product of parts is a squarefree number.
 * @author Gregory Morse
 */
public class A322531 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A322531() {
    super(true, A322531::accept);
  }

  private static boolean accept(final int[] p) {
    if (!FilterSequence.SQUAREFREE.test(Z.valueOf(product(p)))) {
      return false;
    }
    final int weight = Functions.BIG_OMEGA.i(p[0]);
    for (int k = 1; k < p.length; ++k) {
      if (Functions.BIG_OMEGA.i(p[k]) != weight) {
        return false;
      }
    }
    return true;
  }
}
