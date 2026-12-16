package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240492 Number of partitions p of n such that the multiplicity of the median of p is a part of p.
 * @author Gregory Morse
 */
public class A240492 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240492() {
    super(0, false, p -> {
      final long twice = (long) p[p.length / 2] + p[(p.length - 1) / 2];
      return (twice & 1) == 0 && hasMultiplicity(p, twice / 2);
    });
  }
}
