package irvine.oeis.a383;

import irvine.oeis.Combiner;

/**
 * A383090 Number of integer partitions of n having more than one permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383090 extends Combiner {

  /** Construct the sequence. */
  public A383090() {
    super(0, new A383013(), new A383094(), SUBTRACT);
  }
}
