package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014500;

/**
 * A099688 Consider the family of multigraphs enriched by the species of mod-6 sets. Sequence gives number of those multigraphs with 6n edges.
 * @author Gregory Morse
 */
public class A099688 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099688() {
    super(6, new A014500());
  }
}
