package irvine.oeis.a400;

import irvine.oeis.gf.EgfSequence;

/**
 * A400084 Number of sets of vertex-disjoint subgraphs of K_n, where each subgraph is connected and has one or two edges.
 * @author Gregory Morse
 */
public class A400084 extends EgfSequence {

  /** Construct the sequence. */
  public A400084() {
    super(0, "exp(x*(2+x+x^2)/2)");
  }
}
