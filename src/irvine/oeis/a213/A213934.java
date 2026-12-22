package irvine.oeis.a213;

import irvine.math.group.NecklaceOrbits;
import irvine.oeis.a226.A226874;
import irvine.oeis.triangle.DirectArray;
import irvine.oeis.triangle.LambdaTable;

/**
 * A213934 Triangle with entry a(n,m) giving the number of necklaces of n beads (C_N symmetry) with n colors available for each bead, but only m distinct fixed colors, say c[1],...,c[m], are present, with m from {1,...,n} and n&gt;=1.
 * @author Gregory Morse
 */
public class A213934 extends LambdaTable {

  private static final DirectArray WORDS = new A226874();

  /** Construct the sequence. */
  public A213934() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> NecklaceOrbits.necklaces(n, d -> WORDS.a(d, k)));
  }
}
