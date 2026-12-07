package irvine.oeis.a130;

import irvine.math.set.IntegerPermutation;
import irvine.oeis.CatalanBlockCycleSequence;

/**
 * A130379 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A130369/A130370.
 * A130369/A130370.
 * @author Gregory Morse
 */
public class A130379 extends CatalanBlockCycleSequence {

  /** Construct the sequence. */
  public A130379() {
    super(A130369::transform, IntegerPermutation::lcmCycleSizes);
  }
}
