package irvine.oeis.a262;

import irvine.oeis.triangle.FareyGapComparison;

/**
 * A262670 Consider the Farey sequence of order n, F_n, and that the average distance between any two adjacent pairs in F_n is 1/A002088(n). Then a(n) is the number of adjacent pairs whose difference is the average.
 * @author Gregory Morse
 */
public class A262670 extends FareyGapComparison {
  /** Construct the sequence. */
  public A262670() {
    super(true);
  }
}
