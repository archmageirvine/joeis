package irvine.oeis.a367;

import irvine.oeis.PrimeIndexFilter;

/**
 * A367586 Numbers whose prime indices have a multiset multiplicity kernel (in which each prime exponent becomes the least prime factor with that exponent) that is all ones {1,1,...}. Positions of powers of 2 in A367580.
 * @author Gregory Morse
 */
public class A367586 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A367586() {
    super(1, p -> p.length() == 0 || (p.containsOne() && p.uniform()));
  }
}
