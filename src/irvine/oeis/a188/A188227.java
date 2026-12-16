package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188227 Number of nondecreasing arrangements of n numbers in -(2n-2)..(2n-2) with sum zero and not more than two numbers equal.
 * @author Gregory Morse
 */
public class A188227 extends ArraySelector {

  /** Construct the sequence. */
  public A188227() {
    super(1, new SymmetricZeroSumArray(Rule.TWICE), 1, n -> new int[] {n, n});
  }
}
