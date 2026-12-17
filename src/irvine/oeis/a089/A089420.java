package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a082.A082333;
import irvine.util.Permutation;

/**
 * A089420 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A082333/A082334.
 * @author Gregory Morse
 */
public class A089420 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089420() {
    super(new A082333(), Permutation::order);
  }
}
