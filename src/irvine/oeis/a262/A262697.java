package irvine.oeis.a262;

import irvine.oeis.DivisorSubtractionBranches;

/**
 * A262697 a(n)=0 if n is in A259934, otherwise number of nodes (including leaves and the node n itself) in that finite subtree whose root is n and edge-relation is defined by A049820(child) = parent.
 * @author Gregory Morse
 */
public class A262697 extends DivisorSubtractionBranches {

  /** Construct the sequence. */
  public A262697() {
    super(Statistic.SIZE);
  }
}
