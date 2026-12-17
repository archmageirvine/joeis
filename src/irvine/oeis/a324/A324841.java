package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324841 Matula-Goebel numbers of fully recursively anti-transitive rooted trees.
 * @author Gregory Morse
 */
public class A324841 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324841() {
    super(v -> v.children().stream().allMatch(c -> avoids(v, c)));
  }
}
