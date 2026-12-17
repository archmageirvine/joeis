package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014507;

/**
 * A099682 Consider the family of multigraphs enriched by the species of ternary sets. Sequence gives number of those multigraphs with 3n loops and arcs.
 * @author Gregory Morse
 */
public class A099682 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099682() {
    super(3, new A014507());
  }
}
