package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.tree.IncreasingTreeNodes;

/**
 * A228855 Nodes of tree generated as follows: (2,3) is an edge, and if (x,y) is an edge, then (y,y+x) and (y,2y+x) are edges.
 * @author Gregory Morse
 */
public class A228855 extends IncreasingTreeNodes {

  /** Construct the sequence. */
  public A228855() {
    super(1, 2, 3, (x, y) -> new Z[] {x.add(y), x.add(y.multiply2())});
  }
}
