package irvine.oeis.a262;

import irvine.oeis.DivisorSubtractionBranches;

/**
 * A262696 a(n)=0 if n is in A259934, otherwise number of terminal nodes (including n itself if it is a leaf) in that finite subtree whose root is n and whose edge-relation is defined by A049820(child) = parent.
 * @author Gregory Morse
 */
public class A262696 extends DivisorSubtractionBranches {

  /** Construct the sequence. */
  public A262696() {
    super(Statistic.LEAVES);
  }
}
