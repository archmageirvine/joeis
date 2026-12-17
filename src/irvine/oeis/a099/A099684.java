package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014500;

/**
 * A099684 Consider the family of multigraphs enriched by the species of quaternary sets. Sequence gives number of those multigraphs with 4n edges.
 * @author Gregory Morse
 */
public class A099684 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099684() {
    super(4, new A014500());
  }
}
