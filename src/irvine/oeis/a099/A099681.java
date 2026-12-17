package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014501;

/**
 * A099681 Consider the family of multigraphs enriched by the species of ternary sets. Sequence gives number of those multigraphs with 3n loops and edges.
 * @author Gregory Morse
 */
public class A099681 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099681() {
    super(3, new A014501());
  }
}
