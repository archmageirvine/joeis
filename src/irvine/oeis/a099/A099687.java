package irvine.oeis.a099;

import irvine.oeis.MultipleBlockTransform;
import irvine.oeis.a014.A014505;

/**
 * A099687 Consider the family of multigraphs enriched by the species of quaternary sets. Sequence gives number of those multigraphs with 4n arcs.
 * @author Gregory Morse
 */
public class A099687 extends MultipleBlockTransform {

  /** Construct the sequence. */
  public A099687() {
    super(4, new A014505());
  }
}
