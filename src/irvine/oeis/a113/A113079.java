package irvine.oeis.a113;

import irvine.oeis.a093.A093729;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A113079 Number of tournament sequences: a(n) gives the number of n-th generation descendents of a node labeled (5) in the tree of tournament sequences.
 * @author Gregory Morse
 */
public class A113079 extends TriangleSelector {

  /** Construct the sequence. */
  public A113079() {
    super(0, new A093729(), 0, n -> new int[] {n + 5, 5});
  }
}
