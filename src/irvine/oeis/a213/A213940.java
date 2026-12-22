package irvine.oeis.a213;

import irvine.oeis.SortedColorBracelets;
import irvine.oeis.triangle.LambdaTable;

/**
 * A213940 Triangle with entry a(n,m) giving the number of bracelets of n beads (dihedral D_n symmetry) with n colors available for each bead, but only m distinct fixed colors, say c[1],...,c[m], are present, with m from {1,...,n} and n&gt;=1.
 * @author Gregory Morse
 */
public class A213940 extends LambdaTable {

  /** Construct the sequence. */
  public A213940() {
    super(1, 1, n -> new Integer[] {1, n}, new SortedColorBracelets()::exactly);
  }
}
