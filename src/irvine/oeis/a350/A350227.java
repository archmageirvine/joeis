package irvine.oeis.a350;

import irvine.oeis.a001.A001048;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A350227 Triangular array read by rows.  T(n,k) is the number of partial permutations on [n] with exactly k connected components, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A350227 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A350227() {
    super(0, 1, new A001048());
  }
}
