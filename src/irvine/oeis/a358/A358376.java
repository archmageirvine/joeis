package irvine.oeis.a358;

import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358376 Numbers k such that the k-th standard ordered rooted tree is lone-child-avoiding (counted by A005043).
 * @author Gregory Morse
 */
public class A358376 extends FilterSequence {

  /** Construct the sequence. */
  public A358376() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, p -> p.length != 1));
  }
}
