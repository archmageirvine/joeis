package irvine.oeis.a271;



/**
 * A271708 Triangle read by rows, T(n,k) = Sum_{p in P(n,k)} Aut(p) where P(n,k) are the partitions of n with largest part k and Aut(p) = 1^j[1]*j[1]!*...*n^j[n]*j[n]! where j[m] is the number of parts in the partition p equal to m; for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A271708 extends A271707 {

  /** Construct the sequence. */
  public A271708() {
    super(false);
  }
}
