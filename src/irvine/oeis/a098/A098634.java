package irvine.oeis.a098;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014507;

/**
 * A098634 Consider the family of multigraphs enriched by the species of even sets. Sequence gives number of those multigraphs with 2n loops and arcs.
 * @author Gregory Morse
 */
public class A098634 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A098634() {
    super(2, new A014507());
  }
}
