package irvine.oeis.a318;

import irvine.oeis.MatulaBranchSequence;
import java.util.Arrays;

/**
 * A318612 Matula-Goebel numbers of powerful rooted trees.
 * @author Gregory Morse
 */
public class A318612 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A318612() {
    super(v -> v.outdegree() <= 1 || Arrays.stream(multiplicities(v)).allMatch(k -> k > 1));
  }
}
