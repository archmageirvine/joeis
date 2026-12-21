package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A338909 Numbers of the form prime(x) * prime(y) where x and y have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A338909 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A338909() {
    super(false, p -> p.length == 2 && Functions.GCD.i(p[0], p[1]) > 1);
  }
}
