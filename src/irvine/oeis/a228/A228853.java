package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.tree.IncreasingTreeNodes;

/**
 * A228853 Nodes of tree generated as follows: (1,2) is an edge, and if (x,y) is an edge, then (y,y+x) and (y,2y+x) are edges.
 * @author Gregory Morse
 */
public class A228853 extends IncreasingTreeNodes {

  /** Construct the sequence. */
  public A228853() {
    super(1, 1, 2, (x, y) -> new Z[] {x.add(y), x.add(y.multiply2())});
  }
}
