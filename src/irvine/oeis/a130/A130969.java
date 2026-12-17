package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.CatalanPermutationStatistic;
import irvine.util.Permutation;

/**
 * A130969 Number of cycles in range [A014137(n-1)..A014138(n-1)] of permutations A130935/A130936.
 * @author Gregory Morse
 */
public class A130969 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A130969() {
    super(new A130935(), p -> Z.valueOf(Permutation.countCycles(p)));
  }
}
