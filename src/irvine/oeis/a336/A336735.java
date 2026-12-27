package irvine.oeis.a336;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000027;

/**
 * A336735 Products of elements of A304711.
 * @author Gregory Morse
 */
public class A336735 extends FilterSequence {

  private static boolean isCoprimePartition(final Z n) {
    final PrimeIndexPartition p = new PrimeIndexPartition(n);
    // A304711 excludes a sole distinct part unless it is 1.
    return (p.distinct() > 1 || p.containsOne()) && p.pairs(Relation.COPRIME, true, false);
  }

  private A336735(final RestrictedFactorizationSequence counts) {
    super(1, new A000027(), v -> !counts.a(v).isZero());
  }

  /** Construct the sequence. */
  public A336735() {
    this(new RestrictedFactorizationSequence(A336735::isCoprimePartition, false));
  }
}
