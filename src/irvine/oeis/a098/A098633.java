package irvine.oeis.a098;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014501;

/**
 * A098633 Consider the family of multigraphs enriched by the species of even sets. Sequence gives number of those multigraphs with 2n loops and edges.
 * @author Gregory Morse
 */
public class A098633 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A098633() {
    super(2, new A014501());
  }
}
