package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a071.A071667;
import irvine.util.Permutation;

/**
 * A089879 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A071667/A071668.
 * @author Gregory Morse
 */
public class A089879 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089879() {
    super(new A071667(), Permutation::order);
  }
}
