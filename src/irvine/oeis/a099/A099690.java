package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014507;

/**
 * A099690 Consider the family of multigraphs enriched by the species of mod-6 sets. Sequence gives number of those multigraphs with 6n loops and arcs.
 * @author Gregory Morse
 */
public class A099690 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099690() {
    super(6, new A014507());
  }
}
