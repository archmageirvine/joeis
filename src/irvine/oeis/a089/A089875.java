package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a071.A071665;
import irvine.util.Permutation;

/**
 * A089875 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A071665/A071666.
 * @author Gregory Morse
 */
public class A089875 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089875() {
    super(new A071665(), Permutation::order);
  }
}
