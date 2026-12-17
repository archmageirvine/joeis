package irvine.oeis.a262;

import irvine.oeis.array.DecrementPaths;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262810 Number of lattice paths from {n}^n to {0}^n using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A262810 extends ArraySelector {

  /** Construct the sequence. */
  public A262810() {
    super(0, new DecrementPaths(false), 0, 0, n -> new int[] {n, n}, true);
  }
}
