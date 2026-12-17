package irvine.oeis.a098;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014500;

/**
 * A098632 Consider the family of multigraphs enriched by the species of even sets. Sequence gives number of those multigraphs with 2n edges.
 * @author Gregory Morse
 */
public class A098632 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A098632() {
    super(2, new A014500());
  }
}
