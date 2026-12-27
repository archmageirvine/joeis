package irvine.oeis.a262;

import irvine.oeis.DivisorSubtractionBranches;

/**
 * A262522 a(n)=0 if n is in A259934, otherwise the largest term in A045765 from which one can reach n by iterating A049820 zero or more times.
 * @author Gregory Morse
 */
public class A262522 extends DivisorSubtractionBranches {

  /** Construct the sequence. */
  public A262522() {
    super(Statistic.MAXIMUM);
  }
}
