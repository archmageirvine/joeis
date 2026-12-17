package irvine.oeis.a317;

import irvine.oeis.MatulaBranchSequence;
import java.util.Arrays;

/**
 * A317705 Matula-Goebel numbers of series-reduced powerful rooted trees.
 * @author Gregory Morse
 */
public class A317705 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A317705() {
    super(v -> Arrays.stream(multiplicities(v)).allMatch(k -> k > 1));
  }
}
