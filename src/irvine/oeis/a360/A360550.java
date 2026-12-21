package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360550 Numbers &gt; 1 whose distinct prime indices have integer median.
 * @author Gregory Morse
 */
public class A360550 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360550() {
    super(false, p -> (median2(Arrays.stream(p).distinct().toArray()) & 1) == 0);
  }
}
