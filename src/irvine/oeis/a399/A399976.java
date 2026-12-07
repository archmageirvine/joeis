package irvine.oeis.a399;

import irvine.oeis.a160.A160870;
import irvine.oeis.triangle.ArraySelector;

/**
 * A399976 Number of sublattices of index n in generic n-dimensional lattice.
 * @author Gregory Morse
 */
public class A399976 extends ArraySelector {

  /** Construct the sequence. */
  public A399976() {
    super(1, new A160870(), 1, n -> new int[] {n, n});
  }
}
