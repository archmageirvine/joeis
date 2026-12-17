package irvine.oeis.a098;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014505;

/**
 * A098635 Consider the family of multigraphs enriched by the species of even sets. Sequence gives number of those multigraphs with 2n arcs.
 * @author Gregory Morse
 */
public class A098635 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A098635() {
    super(2, new A014505());
  }
}
