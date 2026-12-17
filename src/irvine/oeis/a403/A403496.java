package irvine.oeis.a403;

import irvine.oeis.BoundedIndegreeDigraphs;

/**
 * A403496 Number of strongly connected digraphs on n labeled nodes in which every node has in-degree at most 3.
 * @author Gregory Morse
 */
public class A403496 extends BoundedIndegreeDigraphs {

  /** Construct the sequence. */
  public A403496() {
    super(3, true);
  }
}
