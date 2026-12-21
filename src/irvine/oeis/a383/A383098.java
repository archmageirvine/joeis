package irvine.oeis.a383;

import irvine.oeis.Combiner;

/**
 * A383098 Number of integer partitions of n having at least one permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383098 extends Combiner {

  /** Construct the sequence. */
  public A383098() {
    super(0, new A383097(), new A383095(), ADD);
  }
}
