package irvine.oeis.a403;

import irvine.oeis.BoundedIndegreeDigraphs;

/**
 * A403294 Number of digraphs on n labeled nodes in which every node has in-degree at most 2 and some node can reach every node by a directed path.
 * @author Gregory Morse
 */
public class A403294 extends BoundedIndegreeDigraphs {

  /** Construct the sequence. */
  public A403294() {
    super(2, false);
  }
}
