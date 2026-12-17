package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014505;

/**
 * A099691 Consider the family of multigraphs enriched by the species of mod-6 sets. Sequence gives number of those multigraphs with 6n arcs.
 * @author Gregory Morse
 */
public class A099691 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099691() {
    super(6, new A014505());
  }
}
