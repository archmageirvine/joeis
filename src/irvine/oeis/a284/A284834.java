package irvine.oeis.a284;

import irvine.oeis.PrimePartitionMultiplicity;

/**
 * A284834 Expansion of Sum_{i&gt;=2} x^prime(i)/(1 - x^prime(i)) * Product_{j=2..i} 1/(1 - x^prime(j)).
 * @author Gregory Morse
 */
public class A284834 extends PrimePartitionMultiplicity {

  /** Construct the sequence. */
  public A284834() {
    super(false, true);
  }
}
