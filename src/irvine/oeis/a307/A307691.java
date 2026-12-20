package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307691 Clique covering and independence number of the n-Menger sponge graph.
 * @author Georg Fischer
 */
public class A307691 extends LambdaSequence {

  /** Construct the sequence. */
  public A307691() {
    // At each ternary place there are 8 even and 12 odd coordinate sums,
    // so the larger color class has size (20^n + 4^n)/2.
    // Match recursively inside the 20 copies, leaving only vertices with
    // z central and x,y using digits 0 and 2. In each outer z layer pair
    // adjacent copies around the 8-cycle: their exposed vertices match
    // across the common faces. The four middle copies give the same
    // invariant at the next scale. Matched edges and remaining singletons
    // thus give a clique cover of the size of the independent color class.
    super(1, n -> Z.valueOf(20).pow(n).add(Z.FOUR.pow(n)).divide2());
  }
}
