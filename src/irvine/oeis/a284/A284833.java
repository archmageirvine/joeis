package irvine.oeis.a284;

import irvine.oeis.PrimePartitionMultiplicity;

/**
 * A284833 Expansion of Sum_{i&gt;=1} x^prime(i)/(1 - x^prime(i)) * Product_{j=1..i} 1/(1 - x^prime(j)).
 * @author Gregory Morse
 */
public class A284833 extends PrimePartitionMultiplicity {

  /** Construct the sequence. */
  public A284833() {
    super(false, false);
  }
}
