package irvine.oeis.a088;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a001.A001190;

/**
 * A088326 Triangle T(n,k) (n&gt;=1, 1&lt;=k&lt;=n) read by rows, giving number of Piet Hut's "coat-hanger" arrangements: unlabeled forests of rooted trees with n edges and k connected components, in which the outdegree of each node is &lt;= 2 and the symmetric group acts on the components.
 * @author Gregory Morse
 */
public class A088326 extends MultisetComponents {

  /** Construct the sequence. */
  public A088326() {
    super(1, new A001190().skip(2));
  }
}
