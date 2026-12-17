package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014501;

/**
 * A099685 Consider the family of multigraphs enriched by the species of quaternary sets. Sequence gives number of those multigraphs with 4n loops and edges.
 * @author Gregory Morse
 */
public class A099685 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099685() {
    super(4, new A014501());
  }
}
