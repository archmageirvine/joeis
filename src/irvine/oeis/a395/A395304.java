package irvine.oeis.a395;

import irvine.oeis.a383.A383713;
import irvine.oeis.a393.A393235;

/**
 * A395304 Triangle read by rows: T(n,k) is the number of ordered rooted trees with total edge weight n and k edges such that all groups of sibling edges have weights in standard order.
 * @author Gregory Morse
 */
public class A395304 extends A393235 {

  /** Construct the sequence. */
  public A395304() {
    super(new A383713().skip(1), true);
  }
}
