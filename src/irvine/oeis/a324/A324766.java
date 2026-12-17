package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.MatulaBranchSequence;

/**
 * A324766 Matula-Goebel numbers of recursively anti-transitive rooted trees.
 * @author Gregory Morse
 */
public class A324766 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324766() {
    super(v -> branches(v).allMatch(k -> Functions.GCD.l(k, v.number()) == 1));
  }
}
