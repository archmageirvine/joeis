package irvine.oeis.a275;

/**
 * A275446 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {2,1,3,5,7,9,...} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A275446 extends A275438 {

  /** Construct the sequence. */
  public A275446() {
    super(k -> k == 2 || k % 2 == 1, 3);
  }
}
