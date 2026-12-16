package irvine.oeis.a380;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A380216 Numbers whose prime indices have (product)/(sum) equal to an integer &gt; 1.
 * @author Gregory Morse
 */
public class A380216 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A380216() {
    super(false, p -> product(p) > sum(p) && product(p) % sum(p) == 0);
  }
}
