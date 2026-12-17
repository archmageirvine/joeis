package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a082.A082355;
import irvine.util.Permutation;

/**
 * A089428 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A082355/A082356.
 * @author Gregory Morse
 */
public class A089428 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089428() {
    super(new A082355(), Permutation::order);
  }
}
