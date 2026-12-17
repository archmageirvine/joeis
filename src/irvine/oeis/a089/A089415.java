package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a071.A071655;
import irvine.util.Permutation;

/**
 * A089415 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A071655/A071656.
 * @author Gregory Morse
 */
public class A089415 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089415() {
    super(new A071655(), Permutation::order);
  }
}
