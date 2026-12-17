package irvine.oeis.a113;

import irvine.oeis.a093.A093729;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A113077 Column 3 of square table A093729; a(n) gives the number of n-th generation descendents of a node labeled (3) in the tree of tournament sequences, for n&gt;=0.
 * @author Gregory Morse
 */
public class A113077 extends TriangleSelector {

  /** Construct the sequence. */
  public A113077() {
    super(0, new A093729(), 0, n -> new int[] {n + 3, 3});
  }
}
