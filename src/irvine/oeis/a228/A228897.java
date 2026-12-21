package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.tree.IncreasingTreeNodes;

/**
 * A228897 Nodes of tree generated as follows: (1,2) is an edge, and if (x,y) is an edge, then (y,x+y) and (y,x*y) are edges.
 * @author Gregory Morse
 */
public class A228897 extends IncreasingTreeNodes {

  /** Construct the sequence. */
  public A228897() {
    super(1, 1, 2, (x, y) -> new Z[] {x.add(y), x.multiply(y)});
  }
}
