package irvine.oeis.a403;

import irvine.oeis.BoundedIndegreeDigraphs;

/**
 * A403295 Number of digraphs on n labeled nodes in which every node has in-degree at most 3 and some node can reach every node by a directed path.
 * @author Gregory Morse
 */
public class A403295 extends BoundedIndegreeDigraphs {

  /** Construct the sequence. */
  public A403295() {
    super(3, false);
  }
}
