package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a071.A071663;
import irvine.util.Permutation;

/**
 * A089871 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A071663/A071664.
 * @author Gregory Morse
 */
public class A089871 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089871() {
    super(new A071663(), Permutation::order);
  }
}
