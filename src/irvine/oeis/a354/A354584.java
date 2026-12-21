package irvine.oeis.a354;

import irvine.oeis.CompositionParts;
import irvine.oeis.PrimeIndexRows;

/**
 * A354584 Irregular triangle read by rows where row k lists the run-sums of the multiset (weakly increasing sequence) of prime indices of n.
 * @author Gregory Morse
 */
public class A354584 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A354584() {
    super(1, p -> CompositionParts.runSums(reverse(p)));
  }
}
