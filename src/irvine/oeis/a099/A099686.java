package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014507;

/**
 * A099686 Consider the family of multigraphs enriched by the species of quaternary sets. Sequence gives number of those multigraphs with 4n loops and arcs.
 * @author Gregory Morse
 */
public class A099686 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099686() {
    super(4, new A014507());
  }
}
