package irvine.oeis.a275;

/**
 * A275444 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,2,3} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A275444 extends A275438 {

  /** Construct the sequence. */
  public A275444() {
    super(k -> k <= 3, 3);
  }
}
