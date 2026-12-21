package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A387577 Numbers k such that it is not possible to choose a sequence of distinct integer partitions, one of each prime index of k (with multiplicity).
 * @author Gregory Morse
 */
public class A387577 extends FilterSequence {

  /** Construct the sequence. */
  public A387577() {
    super(1, new A000027(), n -> !A387180.choosable(n, p -> Functions.PARTITIONS.z(Functions.PRIME_PI.z(p))));
  }
}
