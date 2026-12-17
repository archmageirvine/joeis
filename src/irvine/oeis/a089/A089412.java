package irvine.oeis.a089;

import irvine.oeis.CatalanPermutationStatistic;
import irvine.oeis.a074.A074683;
import irvine.util.Permutation;

/**
 * A089412 Least common multiple of all cycle sizes in range [A014137(n-1)..A014138(n-1)] of permutation A074683/A074684.
 * @author Gregory Morse
 */
public class A089412 extends CatalanPermutationStatistic {

  /** Construct the sequence. */
  public A089412() {
    super(new A074683(), Permutation::order);
  }
}
