package irvine.oeis.a403;

import irvine.oeis.BoundedIndegreeDigraphs;

/**
 * A403495 Number of strongly connected digraphs on n labeled nodes in which every node has in-degree at most 2.
 * @author Gregory Morse
 */
public class A403495 extends BoundedIndegreeDigraphs {

  /** Construct the sequence. */
  public A403495() {
    super(2, true);
  }
}
