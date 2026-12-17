package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014500;

/**
 * A099680 Consider the family of multigraphs enriched by the species of ternary sets. Sequence gives number of those multigraphs with 3n edges.
 * @author Gregory Morse
 */
public class A099680 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099680() {
    super(3, new A014500());
  }
}
