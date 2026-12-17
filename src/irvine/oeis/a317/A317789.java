package irvine.oeis.a317;

import irvine.oeis.MatulaBranchSequence;

/**
 * A317789 Matula-Goebel numbers of rooted trees that are not locally nonintersecting.
 * @author Gregory Morse
 */
public class A317789 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A317789() {
    super(t -> t.nodes().anyMatch(v -> v.outdegree() > 1 && !coprime(v)), v -> true);
  }
}
