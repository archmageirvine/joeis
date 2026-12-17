package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014501;

/**
 * A099689 Consider the family of multigraphs enriched by the species of mod-6 sets. Sequence gives number of those multigraphs with 6n loops and edges.
 * @author Gregory Morse
 */
public class A099689 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099689() {
    super(6, new A014501());
  }
}
