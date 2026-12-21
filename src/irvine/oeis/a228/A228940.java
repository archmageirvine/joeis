package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.tree.IncreasingTreeNodes;

/**
 * A228940 Nodes of tree generated as follows: (1,2) is an edge, and if (x,y) is an edge, then (y, y^2 - x^2) and (y, y^2 + x^2) are edges.
 * @author Gregory Morse
 */
public class A228940 extends IncreasingTreeNodes {

  /** Construct the sequence. */
  public A228940() {
    super(1, 1, 2, (x, y) -> new Z[] {y.square().subtract(x.square()), y.square().add(x.square())});
  }
}
