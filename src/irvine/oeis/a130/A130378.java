package irvine.oeis.a130;

import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;
import irvine.oeis.CatalanBlockCycleSequence;

/**
 * A130378 Maximum cycle size in range [A014137(n-1)..A014138(n-1)] of permutation A130369/A130370.
 * @author Gregory Morse
 */
public class A130378 extends CatalanBlockCycleSequence {

  /** Construct the sequence. */
  public A130378() {
    super(A130369::transform, p -> Z.valueOf(IntegerPermutation.maximumCycleSize(p)));
  }
}
