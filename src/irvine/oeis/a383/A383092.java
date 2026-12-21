package irvine.oeis.a383;

import irvine.oeis.Combiner;
import irvine.oeis.a382.A382915;

/**
 * A383092 Number of integer partitions of n having at most one permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383092 extends Combiner {

  /** Construct the sequence. */
  public A383092() {
    super(0, new A382915(), new A383094(), ADD);
  }
}
