package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a071.A071661;
import irvine.util.Permutation;

/**
 * A089403 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A071661/A071662.
 * @author Gregory Morse
 */
public class A089403 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089403() {
    super(new A071661(), Permutation::order);
  }
}
