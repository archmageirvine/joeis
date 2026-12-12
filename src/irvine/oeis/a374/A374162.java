package irvine.oeis.a374;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A374162 a(n) is the number of permutations of size n ending with n whose n left-to-right maxima are consecutive and nonadjacent.
 * @author Gregory Morse
 */
public class A374162 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A374162() {
    super(1, "[[0],[2,-1],[4,-2],[4,-1],[1]]", "[1,0,1]");
  }
}
